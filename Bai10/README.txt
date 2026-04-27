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

Lỗi 3: Maven Surefire Plugin phiên bản cũ không tương thích với JUnit 5
Vị trí lỗi: File Bai10/pom.xml, nằm ở cấu hình plugin maven-surefire-plugin trong thẻ <build>.
Đoạn log bằng chứng từ GitHub Actions:
-[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:2.12.4:test (default-test) on project
 shipping-app: Execution default-test of goal org.apache.maven.plugins:maven-surefire-plugin:2.12.4:test failed:
 There was an error in the forked process

Giải thích nguyên nhân kỹ thuật: Dự án này sử dụng framework JUnit 5 (org.junit.jupiter) để viết Unit Test.
Tuy nhiên, plugin chịu trách nhiệm chạy test của Maven là maven-surefire-plugin lại được cấu hình ở phiên bản 2.12.4.
Đây là một phiên bản rất cũ, chỉ hỗ trợ tốt cho JUnit 3 và 4.
Để plugin này có thể nhận diện và thực thi được các class test của JUnit 5, nó yêu cầu phiên bản tối thiểu từ 2.22.0 trở lên.

Cách sửa: Nâng cấp phiên bản của maven-surefire-plugin lên 2.22.2.
Sửa xong, commit và push lên GitHub. Lúc này toàn bộ 3 lỗi đã được khắc phục, pipeline sẽ chạy xanh (Success) hoàn toàn.