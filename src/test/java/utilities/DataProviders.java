package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name = "loginData")
	public String[][] getData() throws IOException {
		
		
		String path = "./testData/testData.xlsx"; //path of the excel file
		ExcelUtility xlutil = new ExcelUtility(path); //creating object of ExcelUtility class to access its methods
		
		int totalrows = xlutil.getRowCount("Sheet1"); //getting total number of rows in the excel sheet
		int totalcols = xlutil.getCellCount("Sheet1", 1); //getting total number of columns in the excel sheet
		
		String loginData[][] = new String[totalrows][totalcols]; //creating 2D array to store the data from excel sheet
		
		for (int i = 1; i <= totalrows; i++) { //looping through the rows of the excel sheet
			for (int j = 0; j < totalcols; j++) { //looping through the columns of the excel sheet
				loginData[i - 1][j] = xlutil.getCellData("Sheet1", i, j); //storing the data from excel sheet into the 2D array
			}
		}
		
		return loginData; //returning the 2D array containing the data from excel sheet
		
		
		 
	}	
	
	@DataProvider(name = "createAccountData")
	public String[][] getDataforlogin() throws IOException {
		
		
		String path = "./testData/testData.xlsx"; //path of the excel file
		ExcelUtility xlutil = new ExcelUtility(path); //creating object of ExcelUtility class to access its methods
		
		System.out.println("createAccountData DataProvider started");

		
		
		int totalrows = xlutil.getRowCount("Sheet2"); //getting total number of rows in the excel sheet
		int totalcols = xlutil.getCellCount("Sheet2", 1); //getting total number of columns in the excel sheet
		
		String createAccountData[][] = new String[totalrows][totalcols]; //creating 2D array to store the data from excel sheet
		
		for (int i = 1; i <= totalrows; i++) { //looping through the rows of the excel sheet
			for (int j = 0; j < totalcols; j++) { //looping through the columns of the excel sheet
				createAccountData[i - 1][j] = xlutil.getCellData("Sheet2", i, j); //storing the data from excel sheet into the 2D array
			}
			System.out.println("Total Rows: " + totalrows);
			System.out.println("Total Columns: " + totalcols);
		}
		
		return createAccountData; //returning the 2D array containing the data from excel sheet
		
		
		 
	}	

}
