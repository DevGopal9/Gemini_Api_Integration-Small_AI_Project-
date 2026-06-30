
import java.net.*;
import java.net.http.*;

class Demo
{
	private static final String API_KEY="-----";  // Here pass your 'gemini key'
	private static final String API_URL="https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="+API_KEY;

	
	public static void main(String ar[])throws Exception
	{
		
		String js="""
		{
			
			"contents": [
			{
				"parts": [
				{
					"text": "What is scope of spring ai in future?,in short"
				}
				         ]
						 
			}
			            ]
						
		}""";
		
		URI ur=URI.create(API_URL); //GET
		
		HttpRequest.Builder builder= HttpRequest.newBuilder();
		
		builder.header("Content-type","application/json");
		
		builder.POST(HttpRequest.BodyPublishers.ofString(js));
		
		builder.uri(ur);
		
		HttpRequest request = builder.build();
		
		HttpClient client=HttpClient.newHttpClient(); // vehicle
		
		HttpResponse<String> response= client.send(request,HttpResponse.BodyHandlers.ofString());
		
		String s2=response.body();
		
		System.out.println(s2);
	}
}