
B.  Create a README file that includes notes describing where in the code to find the changes you made for each of parts C to J. Each note should include the prompt, file name, line number, and change.
    Created README file
C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.
    mainscreen.html Line 13 - linked CSS page
    mainscreen.html line 15 changed title to Flicker and Flame
    mainscreen.html line 20 changed headline to Flicker and Flame
    mainscreen.html line 22 changed parts to candle accessories
    mainscreen.html line 54 changed product to candles
    mainscreen.html Lines 18-26 Added nav bar
    mainscreen.html Line 14 debugged CSS not linking, removed static from directory (<link rel="stylesheet" href="/css/demo.css">)
    css.demo added Line 1 background color 
    css.demo Line 6 - 41 added nav bar
    outsourcedParForm.html Line 7 Added CSS styling Line added 10-18 navigation bar
    InHouseParForm.html Line 8 Added CSS styling Line added 11-19 navigation bar
    ProductForm.html Line 10 Added CSS styling Line added 13-21 navigation bar

D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.
    Created about.html
    about.html Lines 18 - 26 added nav bar
    about.html lines 29-32 Added About section
    about.html Line 14 debugged CSS not linking, removed static from directory (<link rel="stylesheet" href="/css/demo.css">)
    Added AboutController

E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.
    BootStrapData.java Line 62-68 Added Outsourced part 1 Candle Wick
    BootStrapData.java Line 70-76 Added Outsourced part 2 Glass Jar
    BootStrapData.java Line 79-84 Added Inhouse part 1 Candle Warmer
    BootStrapData.java Line 86-91 Added Inhouse part 2 Wick Trimmer
    BootStrapData.java Line 94-99 Added Inhouse part 3 Tealight Holder
    BootStrapData.java Line 50 Added If statement to ensure inventory only reloads if part is at 0 and prevent duplicates on restart
    BootStrapData.java Line 91 Added If statement to ensure inventory only reloads if product is at 0 and prevent duplicates on restart


Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.

F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
•  The “Buy Now” button must be next to the buttons that update and delete products.
• The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
•  Display a message that indicates the success or failure of a purchase.


Deleted buyNow Controller
AddProductController.java Line 176-85 added buyProductController
AddProductController.java Line 176-85 Linked to Success and Failure pages
Created Failure.html
Created Sucess.html
AddProductController.java Line 176-85 added buyProductController
AddProductController.java Line 182-87 Decrements product by 1

G.  Modify the parts to track maximum and minimum inventory by doing the following:
•  Add additional fields to the part entity for maximum and minimum inventory.
•  Modify the sample inventory to include the maximum and minimum fields.
•  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
•  Rename the file the persistent storage is saved to.
•  Modify the code to enforce that the inventory is between or at the minimum and maximum value.
Mainscreen.html Line 96-97 Added minimum and maximum inventory fields
Part.java Line 31-31 added minimum inventory field to part entity. 
Part.java Lines 94-100  Getters and Setters for minimum inventory field
Part.java Line 33-34 added maximum inventory field to part entity
Part.java Lines 102-108  Getters and Setters for maximum inventory field
application.properties line 6 Changed database name to db102Singer_13
InhousePartForm.html Line 26-27 Added minimum inventory field
InhousePartForm.html Line 30-21 Added maximum inventory field
InhousePartForm.html Line 16 Added "Name" to field name
InhousePartForm.html Line 21 Added "Inventory" to field name
InhousePartForm.html Line 14 Added "Parts ID" to field name
InhousePartForm.html Line 35 Added Error message if user attempts to exceed max inventory
OuthousePartForm.html Line 35 Added Error message if user attempts to exceed max inventory



H.  
EnufPartsValidator.Java Line 36-39 Added additional constraints to prevent Product selection from allowing Parts to fall below minimum


I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.
PartsTest.java Lines 154-159 Created test to check that maxInv is correctly called and returned
PartsTest.java Lines 163-169 Created test to check that minInv is correctly called and returned

J.  Remove the class files for any unused validators in order to clean your code.
src>main>>java>com>example>demo>validators Removed DeletePart validator, which had no uses.

K.  Demonstrate professional communication in the content and presentation of your submission.
