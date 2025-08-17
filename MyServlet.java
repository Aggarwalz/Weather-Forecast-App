package MyPackage;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

/**
 * Servlet implementation class MyServlet
 */
@WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private static final String apiKey = "10edaf1fa44fba9ec04cf0e53091f9ec";
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MyServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("index.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String city = request.getParameter("city");
		
		if(city == null || city.isEmpty()) {
			request.setAttribute("error","City name cannot be empty");
			return;
		}
		
		try
		{
			String urlString = "http://api.openweathermap.org/data/2.5/weather?q="
	                + city + "&appid=" + apiKey + "&units=metric";
			@SuppressWarnings("deprecation")
			URL url = new URL(urlString);
			
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");
			
			int status = conn.getResponseCode();
			if(status!=200)
			{
				request.getRequestDispatcher("index.jsp").forward(request, response);
				return;
			}
			//Read API Response
			BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
			String inputLine;
			StringBuilder content = new StringBuilder();
			
			while((inputLine = in.readLine()) != null)
			{
				content.append(inputLine);
			}
			in.close();
			conn.disconnect();
			
			// Parse JSON
            JSONObject json = new JSONObject(content.toString());
            String weatherCondition = json.getJSONArray("weather").getJSONObject(0).getString("main");
            String description = json.getJSONArray("weather").getJSONObject(0).getString("description");
            double temp = json.getJSONObject("main").getDouble("temp");
            int humidity = json.getJSONObject("main").getInt("humidity");
            double windSpeed = json.getJSONObject("wind").getDouble("speed");
            
            //Set attributes for JSP
            request.setAttribute("city", city);
            request.setAttribute("condition", weatherCondition);
            request.setAttribute("description", description);
            request.setAttribute("temperature", temp);
            request.setAttribute("humidity", humidity);
            request.setAttribute("windSpeed", windSpeed);
            
            //Forward to JSP
            request.getRequestDispatcher("index.jsp").forward(request, response);
            
        } 
		catch (Exception e) 
		{
            e.printStackTrace();
            request.setAttribute("error", "Exception: " + e.getMessage());
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
	}
        
	}
