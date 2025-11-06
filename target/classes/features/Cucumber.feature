Feature: This is demo 
	Scenario Outline: Flipkart
	Then open browser
	Then open the website
	When search"<data>"atlest five letters
	And click the search button
	Then showing of the list
	Then close the Browser
	Examples:
			|data	|
			|ehjds	|
 

	Scenario Outline: Flipkart
	Then open browser
	Then open the website
	When search"<data>"atlest four letters
	And click the search button 
	Then showing of the list
	Then close the Browser
	Examples:
			|data	|
			|ehjd	|
			
	Scenario Outline: Flipkart
	Then open browser
	Then open the website
	When search"<data>"special characters search
	And click the search button 
	Then showing of the list
	Then close the Browser
	Examples:
			|data	|
			|*&^$#@	|

 