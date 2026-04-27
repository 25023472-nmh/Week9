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

Câu 3:Tạo lỗi
Hành động tạo lỗi: Em chủ động thay đổi logic tính toán trong source code để làm sai lệch kết quả, khiến Unit Test chạy thất bại.
Cụ thể, trong file src/main/java/com/lab/ShippingCalculator.java, ở phương thức calculate đối với loại hàng STANDARD,
em cố tình cộng thêm phí phụ thu là 99 đồng.
+Code gốc (đúng): if (type.equals("STANDARD")) return weight * 3000;
+Code cố tình làm sai: if (type.equals("STANDARD")) return weight * 3000 + 99;

Đoạn mã Fail:
[ERROR] Failures:
[ERROR]   ShippingCalculatorTest.testStandard:11 expected: <15000.0> but was: <15099.0>
[INFO]
[ERROR] Tests run: 3, Failures: 1, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
Error: Process completed with exit code 1.

Giải thích nguyên nhân kỹ thuật của lỗi: Lỗi này là do sai lệch logic nghiệp vụ (Business Logic Error) và bị phát hiện bởi
bộ Unit Test tự động.Trong file kiểm thử ShippingCalculatorTest.java, test case testStandard() truyền vào weight = 5 và
loại STANDARD. Nó kỳ vọng hàm sẽ tính toán và trả về chính xác con số 15000.0 (vì $5 \times 3000 = 15000$).
Tuy nhiên, do mã nguồn bị em sửa thành cộng thêm 99, kết quả thực tế hàm trả về là 15099.0. Hàm assertEquals(15000.0, 15099.0)
so sánh thấy không khớp nên đã ném ra ngoại lệ AssertionFailedError và đánh rớt test case (Fail).
Công cụ Maven (maven-surefire-plugin) phát hiện có test bị Fail nên trả về mã lỗi exit code 1, khiến quy trình Build lập tức bị
đánh dấu là thất bại và hiển thị cảnh báo đỏ trên GitHub Actions.

Sửa và push lại: Em tiến hành xóa bỏ đoạn + 99 sai logic trong file ShippingCalculator.java
Đưa mã nguồn về đúng trạng thái ban đầu (return weight * 3000;).
Sau đó commit và push lại nhánh này lên GitHub.
Lúc này, logic đã chuẩn, bộ test chạy thành công 3/3 (Tests run: 3, Failures: 0) và pipeline đã hoàn toàn xanh trở lại