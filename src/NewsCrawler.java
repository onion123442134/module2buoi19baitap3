import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NewsCrawler {
    public void crawlTitles(String urlString) {
        try {
            // 1. Mở kết nối tới trang web
            URL url = new URL(urlString);
            Scanner scanner = new Scanner(new InputStreamReader(url.openStream(), "UTF-8"));
            scanner.useDelimiter("\\Z");
            String content = scanner.next();
            scanner.close();

            content = content.replaceAll("\\n+", " ").replaceAll("\\s{2,}", " ");

            Pattern pattern = Pattern.compile("title=\"(.*?)\" href=");
            Matcher matcher = pattern.matcher(content);

            System.out.println(" Danh sách tiêu đề tin tức từ: " + urlString + "\n");

            int count = 0;
            while (matcher.find()) {
                count++;
                System.out.println(count + ". " + matcher.group(1));
            }

            if (count == 0) {
                System.out.println(" Không tìm thấy tiêu đề nào — có thể cấu trúc HTML trang đã thay đổi.");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
