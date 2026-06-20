package Test3;

public class DryRun {

	/*
	Q1
	Array = {3, 7, 11, 15, 19, 23, 27, 31, 35, 39, 43, 47} Target = 31
	
	Jump size = 3
	
	Step 1: 
	 at index 0
	   3<31 thefore we jump ahead by 3
	   
	Step 2:
	 at index 3 
	  15<31 we jump by 3
	  
	Step 3:
	 at index 6
	  27<31 we jump by 3
	  
	Step 4:
	 at index 9
	  39>31 we stop
	  
	  We get range 7-8
	  
	  Doing linear search: 
	   at index 7
	     31==31
	     We found the number at index 7.
	     
	     total 4 comparisons.
	     
	     
	 Q2
	 Array = {4, 12, 20, 28, 36, 44, 52, 60, 68, 76} Target = 60
	 
	 Step 1:
	  low = 0 high = 9 pos = 7 value = 60
	   value == target
	   found at index 7
	   
	   Only 1 step
	   
	
	 Q3
	 Array = {2, 5, 8, 12, 16, 21, 25, 30, 36, 42, 49, 55, 61, 68} Target = 42
	 
	 Step 1: 
	  at index 0
	   2<42 therefore we go to 1
	   
	 Step 2:
	  at index 1
	   5<42 we double the index
	   
	 Step 3: 
	  at index 2
	   8<42 we double the index
	   
	 Step 4: 
	  at index 4
	   16<42 we double the index
	   
	 Step 5: 
	  at index 8
	   36<42 we double the index
	   
	 Step 6: 
	  at index 16
	  since 16>high therefore we check at high i.e at 13
	   68>42 stop
	   
	 Therefore target is between 9-12
	  Doing binary search: 
	  
	  Step 1:
	   low = 9 high = 12 mid = 10 value = 49>42
	    therefore high = 9
	    
	  Step 2:
	   low = 9 high = 9 mid = 9 value = 42 == target
	   found at index 9
	   
	   
	 Q4
	 Array = {4, 10, 3, 5, 1}
	 
	   4
     /   \
   10     3
  /  \
 5    1
 
 4,10,3,5,1
 
 
       10
     /    \
    4      3
   / \
  5   1
  
  10,4,3,5,1
  
  
       10
     /    \
    5      3
   / \
  4   1
  
  10,5,3,4,1
  
  The final built max heap array is {10, 5, 3, 4, 1}
  
  
    Q5
    Array = {241, 17, 93, 802, 56, 309}
     
     Sorting one's digit: 
      
      241 = 1
      17 = 7
      93 = 3
      802 = 2
      56 = 6
      309 = 9
      
      bucket 
      1 = 241
      2 = 802
      3 = 93
      6 = 56
      7 = 17
      9 = 309
      
      241,802,93,56,17,309
      
      Sorting ten's digit:
      
      241 = 4
      802 = 0
      93 = 9
      56 = 5
      17 = 1
      309 = 0
      
      bucket
      0 = 802,309
      1 = 17
      4 = 241
      5 = 56
      9 = 93
      
      802,309,17,241,56,93
      
      Sorting hundreadth's digit: 
      
      802 = 8
      309 = 3
      17 = 0
      241 = 2
      56 = 0
      93 = 0
      
      bucket 
      0 = 17,56,93
      2 = 241
      3 = 309
      8 = 802
      
      17,56,93,241,309,802
	  
	
	*/
}
