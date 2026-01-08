package com.project.utility;

import java.util.Random;

public class Util {

	 char[] password =null;
	public   String getOTP()
	{
		
		// create instance of Random class
        Random rand = new Random();
   
        // Generate random integers in range 0 to 999
        int otp = rand.nextInt(1000);
		return String.valueOf(otp);
        
        
}
}
