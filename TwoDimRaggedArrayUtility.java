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



package Project;
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
public final class TwoDimRaggedArrayUtility extends Object
{
	private static final int MAX_ROW = 10;
	private static final int MAX_COLUMN = 10;

	public TwoDimRaggedArrayUtility()
	{
		
	}
	
	public static double[][] readFile(File file) throws FileNotFoundException
	{
		Scanner input = new Scanner(file);
		String[][]temp = new String[MAX_ROW][MAX_COLUMN];
		
		int rowCount = 0;
		
		while(input.hasNextLine() && rowCount < MAX_ROW)
		{
			String line = input.nextLine();		
			String[] array = line.split(" ");
			for(int col = 0; col < MAX_COLUMN && col < array.length;col++)
			{
				temp[rowCount][col] = array[col];
			}
			
			rowCount++;
		}
		
		input.close();
		
		
		if(rowCount==0)
			return null;
		
		double[][] RaggedArray = new double[rowCount][];
		
		for(int i = 0; i < RaggedArray.length;i++)
		{
			int col = 0;
			while(col < MAX_COLUMN && temp[i][col] != null)
			{

				col++;
			}
			RaggedArray[i] = new double[col];
			
			for(int c = 0; c < RaggedArray[i].length; c++)
			{
				RaggedArray[i][c] = Double.parseDouble(temp[i][c]);

			}
			
		}
		
		return RaggedArray;
		
		
		
		
	}
	
	public static void writeToFile(double[][] data, File outputFile) throws FileNotFoundException
	{
		PrintWriter file = new PrintWriter(outputFile);
		
		for(int i = 0; i < data.length;i++)
		{
			for(int c = 0; c< data[i].length;c++)
			{
				file.print(data[i][c]);
				if(c < data[i].length - 1)
					file.print(" ");
			}
			file.println();
		}
		
		file.close();
		
	}
	
	public static double getTotal(double[][] data)
	{
		double temp = 0.0;
		for(int i = 0; i < data.length;i++)
		{
			for(int c = 0; c< data[i].length;c++)
			{
				temp += data[i][c];
			}
		}
		
		return temp;
		
	}
	
	public static double getAverage(double[][] data)
	{
		double temp = 0.0;
		double numberOfElements = 0;
		for(int i = 0; i < data.length;i++)
		{
			for(int c = 0; c< data[i].length;c++)
			{
				temp += data[i][c];
				numberOfElements++;
			}
		}
		
		return temp / numberOfElements;
		
	}
	
	
	public static double getRowTotal(double[][] data, int row)
	{
		double temp = 0.0;
			for(int c = 0; c< data[row].length;c++)
			{
				temp += data[row][c];
			}
		
		
		return temp;
		
	}
	
	public static double getColumnTotal(double[][] data, int col)
	{
		double temp = 0.0;

			for(int r = 0; r< data.length;r++)
			{
				if(col < data[r].length)	
					temp += data[r][col];
			}
		
		
		return temp;
		
	}
	
	public static double getHighestInRow(double[][] data, int row)
	{

		double HighestNumber = data[row][0];
			for(int c = 1; c < data[row].length;c++)
			{
				if(data[row][c] > HighestNumber)	
					HighestNumber = data[row][c];
			}
		
		
		return HighestNumber;
		
	}
	
	public static int getHighestInRowIndex(double[][] data, int row)
	{
		int index = 0;
		double HighestNumber = data[row][0];
			for(int c = 1; c < data[row].length;c++)
			{
				if(data[row][c] > HighestNumber)
				{
					HighestNumber = data[row][c];
					index = c;
				}
			}
		
		
		return index;
		
	}
	
	public static double getLowestInRow(double[][] data, int row)
	{

		double LowestNumber = data[row][0];
			for(int c = 1; c < data[row].length;c++)
			{
				if(data[row][c] < LowestNumber)	
					LowestNumber = data[row][c];
			}
		
		
		return LowestNumber;
		
	}
	
	public static int getLowestInRowIndex(double[][] data, int row)
	{
		int index = 0;
		double LowestNumber = data[row][0];
			for(int c = 1; c < data[row].length;c++)
			{
				if(data[row][c] < LowestNumber)
				{
					LowestNumber = data[row][c];
					index = c;
				}
			}
		
		
		return index;
		
	}
	
	public static double getLowestInColumn(double[][] data, int col)
	{
		int startRow = -1;
	    for (int r = 0; r < data.length; r++) 
	    {
	        if (col < data[r].length) 
	        {
	            startRow = r;
	            break;
	        }
	    }
	    
		double LowestNumber = data[startRow][col];
		for(int r = startRow + 1; r < data.length;r++)
			{
				if(col < data[r].length)
				{
					if(data[r][col] < LowestNumber)
						LowestNumber = data[r][col];
				}
					

			}
		
		
		return LowestNumber;
		
	}
	
	public static int getLowestInColumnIndex(double[][] data, int col)
	{
		
		int startRow = -1;

	    for (int r = 0; r < data.length; r++) 
	    {
	        if (col < data[r].length) 
	        {
	            startRow = r;
	            break;
	        }
	    }
	    
		int index = startRow;

		double LowestNumber = data[startRow][col];
			for(int r = startRow + 1; r < data.length;r++)
			{
				
				if(col < data[r].length)
				{
					if(data[r][col] < LowestNumber)
					{
						LowestNumber = data[r][col];
						index = r;
					}
				}
				
				
				
			}
		
		
		return index;
		
	}
	
	public static double getHighestInColumn(double[][] data, int col)
	{

		
		int startRow = -1;
	    for (int r = 0; r < data.length; r++) 
	    {
	        if (col < data[r].length) 
	        {
	            startRow = r;
	            break;
	        }
	    }
	    
		double HighestNumber = data[startRow][col];
		for(int r = startRow + 1; r < data.length;r++)
			{
			
				if(col < data[r].length)
				{
					if(data[r][col] > HighestNumber)
						HighestNumber = data[r][col];
				}
			

			}
		
		
		return HighestNumber;
		
	}
	
	public static int getHighestInColumnIndex(double[][] data, int col)
	{
		
		int startRow = -1;
	    for (int r = 0; r < data.length; r++) 
	    {
	        if (col < data[r].length) 
	        {
	            startRow = r;
	            break;
	        }
	    }
	    
		int index = 0;
		double HighestNumber = data[startRow][col];
			for(int r = startRow + 1; r < data.length;r++)
			{
				
				if(col < data[r].length)
				{
					if(data[r][col] > HighestNumber)
					{
						HighestNumber = data[r][col];
						index = r;
					}	
				}

				
			}
		
		
		return index;
		
	}
	
	public static double getHighestInArray(double[][] data)
	{
		double HighestNumber = data[0][0];
		for(int i = 0; i < data.length;i++)
		{
			for(int c = 0; c< data[i].length;c++)
			{
				if(data[i][c]> HighestNumber)
					HighestNumber = data[i][c];
			}
		}
		
		return HighestNumber;
		
	}
	
	public static double getLowestInArray(double[][] data)
	{
		double getLowestInArray = data[0][0];
		for(int i = 0; i < data.length;i++)
		{
			for(int c = 0; c< data[i].length;c++)
			{
				if(data[i][c] < getLowestInArray)
					getLowestInArray = data[i][c];
			}
		}
		
		return getLowestInArray;
		
	}
	
	
	
	
	
	
	
	
	
}
