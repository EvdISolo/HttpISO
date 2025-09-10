import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;


    public class SimpleHttpDemo {

        public static final String DEMO_API_URL = "https://raw.githubusercontent.com/netology-code/jd-homeworks/master/http/task1/cats";

        public static final ObjectMapper mapper = new ObjectMapper();

        public static void main(String[] args) {

            try {
                CloseableHttpClient httpClient = createHttpClient();
                HttpGet request = new HttpGet(DEMO_API_URL);
                request.setHeader("Accept", "application/json");
                try (CloseableHttpResponse response = httpClient.execute(request)) {

                    // Получаем JSON строку
                    String jsonResponse = EntityUtils.toString(response.getEntity());

                    // Десериализация в список Post
                    List<Post> posts = mapper.readValue(jsonResponse, new TypeReference<List<Post>>() {});

                    // Фильтрация с помощью Stream API
                    List<Post> filteredPosts = posts.stream()
                            .filter(post -> post.getUpvotes() != null && post.getUpvotes() > 0)
                            .collect(Collectors.toList());

                    // Обработка отфильтрованных постов
                    filteredPosts.forEach(post -> {
                        System.out.println("Id: " + post.getId());
                        System.out.println("Text: " + post.getText());
                        System.out.println("Type: " + post.getType());
                        System.out.println("User: " + post.getUser());
                        System.out.println("Upvotes: " + post.getUpvotes());
                        System.out.println();
                    });
                }

            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }

        private static CloseableHttpClient createHttpClient() {
            return HttpClientBuilder.create()
                    .setUserAgent("Lecture-Demo-Client/1.0")
                    .setDefaultRequestConfig(RequestConfig.custom()
                            .setConnectTimeout(5000)
                            .setSocketTimeout(30000)
                            .setRedirectsEnabled(false)
                            .build()
                    )
                    .build();

        }
    }






