package Project;
/*
 * Class: CMSC203 
 * Instructor: Gary Thai
 * Description: Calculate the Bonuses of Stores based off the categories and data
 * Due: 11/21/2025
 * Platform/compiler:
 * I pledge that I have completed the programming assignment independently.
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Daniel Pham
*/


public class HolidayBonus 
{
	private static final double HIGHEST_BONUS = 5000.0;
	private static final double LOWEST_BONUS = 1000.0;
	private static final double OTHER_BONUS = 2000.0;
	
	public static double[] calculateHolidayBonus(double[][] data)
	{
		
		
		double[] bonus = new double[data.length];
		int maxCol = 0;
		for(int r = 0; r < data.length;r ++)
		{
			if(maxCol < data[r].length)
				maxCol = data[r].length;
		}
		
		for(int c = 0; c< maxCol;c++)
		{
			
			int StoresWithSales = 0;
			for(int r = 0; r < data.length;r++)
			{
				if(c < data[r].length && data[r][c]> 0)
					StoresWithSales++;
			}
			if(StoresWithSales == 0)
				continue;
			
			//If only one store has sales, find the store with sales greater than zero
			if(StoresWithSales == 1)
			{
				for(int r = 0; r< data.length; r++)
				{
					 if (c < data[r].length && data[r][c] > 0)
					 {
						 bonus[r]  += HIGHEST_BONUS;
						 break;
					 }
				}
				continue;
			}
			
			
			int highestIndex = TwoDimRaggedArrayUtility.getHighestInColumnIndex(data, c);
            int lowestIndex = TwoDimRaggedArrayUtility.getLowestInColumnIndex(data, c);
            
            
            if(c < data[highestIndex].length && data[highestIndex][c] > 0)
            	bonus[highestIndex] += HIGHEST_BONUS;
            
            if(c < data[lowestIndex].length && data[lowestIndex][c] > 0)
            	bonus[lowestIndex] += LOWEST_BONUS;
            for(int r = 0; r< data.length; r++)
            {
            	if(r != highestIndex && r != lowestIndex && c < data[r].length && data[r][c] > 0)
            		bonus[r] += OTHER_BONUS;
            }
			
	
			
		}
		return bonus;
		
		
	}
	
	public static double calculateTotalHolidayBonus(double[][] data)
	{
		double temp = 0.0;
		double[] bonus = calculateHolidayBonus(data);
		for(int i = 0; i < bonus.length;i++)
		{
			temp += bonus[i];
		}
		
		return temp;
		
		
	}
	
	
}
