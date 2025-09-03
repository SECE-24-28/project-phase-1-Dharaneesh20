import java.io. *;
import java.util. *;

public class MovieReviewSystem {

	
	private static String FILE_NAME = "reviews.txt";

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("----- Movie Review System -----");

		
		int running = 0;

		
		while (running!=3) 
		{ 
			System.out.println();
			System.out.println("Choose an option:");
			System.out.println("1. Add a review");
			System.out.println("2. Show all reviews");
			System.out.println("3. Exit");
			System.out.print("Enter choice: ");

			String choice = sc.nextLine(); 

			if ("1".equals(choice)) 
			{
				addReview(sc);
			} 
			else if ("2".equals(choice)) 
			{
				readReviews();
			} 
			else if ("3".equals(choice)) 
			{
				running = 3; 
			} 
			else 
			{
				System.out.println("Invalid choice");
			}
		}

		System.out.println("END");
		sc.close();
	}

	private static void addReview(Scanner sc) 
	{
		System.out.print("Enter movie title: ");
		String title = sc.nextLine();
		System.out.print("Enter your review: ");
		String reviewText = sc.nextLine();

		if (title.isEmpty() || reviewText.isEmpty()) 
		{
			System.out.println("Title or review is empty");
			return;
		}

		try (FileWriter writer = new FileWriter(FILE_NAME, true)) 
		{
			writer.write("Movie: " + title + System.lineSeparator());
			writer.write("Review: " + reviewText + System.lineSeparator());
			writer.write("----" + System.lineSeparator());
		} catch (IOException e) 
		{
			System.out.println("Error writing to file: " + e.getMessage());
		}
	}

	
	private static void readReviews() 
	{
		System.out.println();
		System.out.println("----- All Reviews-----");
		FileReader filereader = new FileReader(FILE_NAME);
		try (BufferedReader reader = new BufferedReader(filereader))
		{
			String line;
			while ((line = reader.readLine()) != null) 
			{
				System.out.println(line);
			}
		} 
		catch (IOException e) 
		{
			System.out.println("Error reading file: " + e.getMessage());
		}
	}

	private static void createFileIfMissing() 
	{
		File f = new File(FILE_NAME);
		if (!f.exists())
		{
			try 
			{
				if (f.createNewFile())
				 {
					System.out.println("Created new review file: " + FILE_NAME);
				}
			} 


			catch (IOException e)
			{
				System.out.println("Could not create file: " + e.getMessage());
			}
		}
	}
}
