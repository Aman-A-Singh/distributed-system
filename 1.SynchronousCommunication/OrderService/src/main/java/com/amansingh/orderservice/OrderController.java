package com.amansingh.orderservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final RestTemplate restTemplate;

    public OrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getOrder(@PathVariable String id) {
        String response = restTemplate.getForObject("http://localhost:8082/products/"+id, String.class, id);
        System.out.println("Response: " + response.toString());
        return ResponseEntity.ok("order call successful");
    }


    //Without REST template
    //Too much Boilerplate code

    /*public ResponseEntity<String> getOrder(@PathVariable String id) {

        HttpURLConnection httpURLConnection = null;
        try {
            String url = "http://localhost:8082/products/" + id;

            URL obj = new URL(url);
             *//*
                Creates an Object of HttpURLConnection,
                consider it like an envelop or request,
                in which we specify all the details like URL,
                Request Method, timeouts etc.
                *//*
            httpURLConnection = (HttpURLConnection)
                    obj.openConnection();

            // Setting http request method and header
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("Accept",
                    "application/json");

            // max time to establish TCP connection (ms)
            httpURLConnection.setConnectTimeout(100);
            // max time to wait for server response (ms)
            httpURLConnection.setReadTimeout(500);

             *//*
                Here it opens up a TCP connection and send the HTTP
                request,
                also reads the response.
                TCP connection is created, when we make the
                first Input/Output request on HttpURLConnection such as:
                 - getInputStream()
                 - getResponseCode()
                 - connect() etc....
                 HttpClient object is a wrapper around TCP connection,
                 so before creating new HttpClient object,
                 if first checks with "KeepAliveCache" class,
                 if there is already an object present,
                 if not it creates one object and also puts into the cache.
                 key -> host:port
                 value -> httpClient object
                 *//*
            BufferedReader in =
                    new BufferedReader(new
                            InputStreamReader(httpURLConnection.getInputStream()));

            StringBuilder response = new StringBuilder();
            String responseLine;

            while ((responseLine = in.readLine()) != null) {
                response.append(responseLine);
            }

            in.close();
            System.out.println("Response: " + response.toString());

        } catch (Exception e) {
            // exception handling here
        } finally {
            if (httpURLConnection != null) {
                 *//*
                    If Response is fully read properly,
                    the TCP Connection i.e. HttpClient is returned
                    back to KeepAlive cache else
                     TCP connection get closed. Framework code below:
                     public void disconnect() {
                        if (input Stream Not Fully Read) {
                         httpClient.closeServer(); // Close TCP socket
                        } else {
                        httpClient.finished(); // Return to KeepAlive Cache
                         }
                      }
                     *//*
                httpURLConnection.disconnect();
            }
        }

        return ResponseEntity.ok("order call successful");
    }*/
}
