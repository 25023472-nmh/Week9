Lỗi 1: Không có bước tải mã nguồn (Checkout code) về máy chủ GitHub Actions
Vị trí lỗi: File .github/workflows/bai10.yml (thiếu bước ở ngay dưới steps:).

Đoạn log bằng chứng từ GitHub Actions:
Đoạn mã:
[ERROR] The goal you specified requires a project to execute but there is no POM in this directory (/).
Please verify you invoked Maven from the correct directory.
Error: Process completed with exit code 1.

Giải thích nguyên nhân kỹ thuật:
-Khi pipeline của GitHub Actions được kích hoạt, nó chạy trên một máy chủ ảo (runner) hoàn toàn trống.
 File YAML ban đầu nhảy thẳng vào việc cài đặt JDK và chạy lệnh mvn package mà không có bước tải code từ kho lưu trữ GitHub
 về runner. Do không có code và không có file pom.xml, Maven báo lỗi không tìm thấy dự án để build.

Cách sửa: Thêm action actions/checkout@v3 vào dòng đầu tiên của phần steps. Sửa xong, commit và push lên GitHub để pipeline
          xanh lại bước này:
           steps:
            - name: Checkout code
              uses: actions/checkout@v3

Lỗi 2: Phiên bản thư viện (dependency) ảo, không tồn tại
Vị trí lỗi: File Bai10/pom.xml, nằm ở cấu hình phiên bản của thư viện logback-classic.
Đoạn log bằng chứng từ GitHub Actions:
 -Failed to execute goal on project shipping-app: Could not resolve dependencies for project com.lab:shipping-app:jar:1.0-SNAPSHOT
  Error:  dependency: ch.qos.logback:logback-classic:jar:9.9.9 (compile)
  Error:  	Could not find artifact ch.qos.logback:logback-classic:jar:9.9.9 in central (https://repo.maven.apache.org/maven2)
  Error:
  Error:  -> [Help 1]
  Error:
  Error:  To see the full stack trace of the errors, re-run Maven with the -e switch.
  Error:  Re-run Maven using the -X switch to enable full debug logging.
  Error:
  Error:  For more information about the errors and possible solutions, please read the following articles:
  Error:  [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/DependencyResolutionException
  Error: Process completed with exit code 1.

Giải thích nguyên nhân kỹ thuật: File pom.xml đang khai báo thư viện logback-classic với phiên bản là 9.9.9.
Đây là một phiên bản không có thật trên kho lưu trữ trung tâm của Maven (Maven Central Repository).
->Do đó, khi chạy lệnh build, Maven không thể tải được gói jar của thư viện này về, dẫn đến quá trình build bị gián đoạn và
  báo lỗi (Could not resolve dependencies).

Cách sửa:
Đổi <version>9.9.9</version> thành một phiên bản thực tế đang được hỗ trợ, ví dụ 1.4.14.
Sửa xong, commit và push lên GitHub để pipeline vượt qua lỗi này.

Lỗi 3: Lỗi xanh giả (False Positive) do Maven Surefire Plugin bỏ qua Unit Test
Vị trí lỗi: File pom.xml, cấu hình maven-surefire-plugin đang ở phiên bản 2.12.4.

Bằng chứng (Log từ GitHub Actions):

Đoạn mã
[INFO] Tests run: 0, Failures: 0, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
Giải thích nguyên nhân kỹ thuật: Pipeline báo tích xanh (Success) nhưng thực chất đây là một "tích xanh giả" (False Positive).
Dự án sử dụng framework JUnit 5 (org.junit.jupiter) để viết test, nhưng plugin chịu trách nhiệm chạy test là
maven-surefire-plugin lại được cấu hình ở bản 2.12.4 (quá cũ). Bản này không hỗ trợ nhận diện JUnit 5
dẫn đến việc nó bỏ qua toàn bộ file test trong dự án (Tests run: 0). Một CI pipeline sinh ra để tự động kiểm thử mà
 lại không chạy một test case nào thì được coi là một pipeline hỏng (broken).

Cách sửa: Nâng cấp phiên bản của maven-surefire-plugin lên 2.22.2 (phiên bản bắt đầu hỗ trợ tốt JUnit 5).
Sau khi nâng cấp, log ghi nhận Tests run: 3, chứng tỏ pipeline đã thực sự quét được thư viện JUnit 5, thực thi test và
pass thành công.