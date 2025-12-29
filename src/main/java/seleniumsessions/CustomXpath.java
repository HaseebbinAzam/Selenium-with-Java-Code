package seleniumsessions;

import org.openqa.selenium.By;

public class CustomXpath {

	public static void main(String[] args) {
	
		//xpath : it is an address of an element in the HTML DOM
		//XPath (XML Path Language) is a query language used to navigate and locate nodes
		//(elements, attributes, text, etc.) within an XML or HTML DOM structure using path-like expressions.
		
		//1. abosulte xpath
		//2. relative xpath/custom xpath
		
		
		/*
		 * X-Path code sheet

Capture Group - CG

Formulas

1. by attr ---> //htmltag[@attr='value'] ,   //input[@id]


2. and  ---> //htmltag[@attr1='value' and @attr2='value' and @attr3='value']  


3. or --->   //htmltag[@attr1='value' or @attr2='value']


4. * --->  //*[@attr='value']


5. text()  --->  //htmltag[text()='value']


6. contains() with attribute --->  //htmltag[contains(@attr,'value')]  ,    //htmltag[contains(@attr1,'value') and @attr2='value']


7. contains() with text() ---> //htmltag[contains(text(),'value')]


8. starts-with() ----- >   //htmltag[starts-with(@attr,'value')]


9. starts-with() with text() ----->  //htmltag[starts-with(text(),'value')]

//ends-with: not available


10. indexing in xpath ----->    (//htmltag[text()='value'])[Index]     --->(Capture Group)[Index]


11. position() ------> (//htmltag[@attr])[position()=Index]


12. last() -----> (//htmltag[@attr])[last()]   ------> (Capture Group)[last()]


13. text with space -- use function normaize-space()  -----> //htmltag[normalize-space()='Text'] 


		 */
		
		
		
		//htmltag[@attr='value']
				//input[@id='input-email']
				//input[@name='email']
				//input[@placeholder='E-Mail Address']
				
				//input -- 6 - FEs
				//input[@id]
				//input[@placeholder]
				
				//htmltag[@attr1='value' and @attr2='value' and @attr3='value']
				//input[@id='input-firstname' and @type='text' and @name='firstname']
				//input[@id='input-firstname' and @type='text' and @name]
				//input[@id and @type and @name]
				
				//htmltag[@attr1='value' or @attr2='value']
				//input[@type='text' or @name='search' or @type='email']
				
				//*[@attr='value']
				//*[@type='text'] -- 100:3
				//input[@type='text'] -- 14:3 --better performance
				
				//text() in xpath:
				//htmltag[text()='value']
				//h1[text()='Register Account']
				//legend[text()='Your Personal Details']
				//a[text()='My Account']
				//a[@href='https://naveenautomationlabs.com/opencart/index.php?route=account/login']
				
				//contains() in xpath:
				//contains with attribute:
				//htmltag[contains(@attr,'value')]
				//input[contains(@id,'email')]
				//input[contains(@placeholder,'E-Mail')]
				
				//htmltag[contains(@attr1,'value') and @attr2='value']
				//input[contains(@placeholder,'E-Mail') and @name='email']
				
				//input[contains(@id='email')] -- wrong xpath
				
				//htmltag[contains(@attr1,'value') and contains(@attr2,'value')]
				//input[contains(@placeholder,'E-Mail') and contains(@id,'email')]
				
				//dynamic elements with dynamic attributes
				// <input id=firstname_12345/>
				// <input id=firstname_98878/>
				// <input id=firstname_76543/>
				//By.id("firstname_12345");
				
				//input[contains(@id,'firstname_')]
				
				//contains() with text():
				//htmltag[contains(text(),'value')]
				//h2[contains(text(),'New')]
				//p[contains(text(),'keep track of the orders')]
				//a[contains(text(),'Conditions')]
				//a[contains(text(),'Address') and @class='list-group-item']
				//a[@class='list-group-item' and contains(text(),'Address')]
				
				//starts-with():
				//htmltag[starts-with(@attr,'value')]
				//a[starts-with(@id,'firstname_')]
				//input[starts-with(@placeholder,'E-Mail')]
				//input[starts-with(@placeholder,'E-Mail') and contains(@id,'email')]
				
				//starts-with() with text():
				//htmltag[starts-with(text(),'value')]
				//p[starts-with(text(),'By creating an account')]
				
				//ends-with: not available
				
				//indexing in xpath:
				// (//a[text()='Forgotten Password'])[2]
				By.xpath("(//a[text()='Forgotten Password'])[2]");
				// (//input[@id])[6]
				
				//position() :
				// (//input[@id])[position()=1]
				// (//input[@id])[1]
				
				//last():
				// (//input[@id])[last()]
				// (//input[@id])[last()-1]
				// (//input[@id])[last()-last()+1]
				
				// ((//div[@class='navFooterVerticalRow navAccessibility']/div[@class='navFooterLinkCol navAccessibility'])[last()]//a)[last()]		
				
				//text with space:
				//label[normalize-space()='Yes']
				//label[normalize-space()='No']

	}

}
