
B.  Create a README file that includes notes describing where in the code to find the changes you made for each of parts C to J. Each note should include the prompt, file name, line number, and change.
    Created README file
C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.
    mainscreen.html Line 13 - linked CSS page - Added Color scheme of #f7f4ef for the body background and font color in navigation bar, #3C1212 background for the navbar. 
    Changed primary button to in line block, adjusted padding and enlarged font for readability. border color is #6C1212, background is #e4a86a. Added #9d714e; as hover color for button

    mainscreen.html line 15 updated <title> tage to Flicker and Flame to display correct title in browser tab
    mainscreen.html line 20 changed main headline to Flicker and Flame to match updated branding
    mainscreen.html line 22 changed "parts" to candle accessories for better consistency and to give parts new name
    mainscreen.html line 54 changed "product" to candles, reflecting store items
    mainscreen.html Lines 18-26 Added nav bar, includes the title and structured links to home page and about page
    mainscreen.html Line 14 debugged CSS not linking, removed static from directory (<link rel="stylesheet" href="/css/demo.css">)
    outsourcedParForm.html Line 7 Added CSS styling Line added 10-18 navigation bar, extends CSS styling from mainpage and keeps consistent Home & About links at top of page
    InHouseParForm.html Line 8 Added CSS styling Line added 11-19 navigation bar, extends CSS styling from mainpage and keeps consistent Home & About links at top of page
    ProductForm.html Line 10 Added CSS styling Line added 13-21 navigation bar, extends CSS styling from mainpage and keeps consistent Home & About links at top of page

D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.
    Created about.html - Provide details about the candle shop and products.
    about.html Lines 18 - 26 -Implemented navigational bar with links to Home page about About page
    about.html lines 29-32 Added About section to provide company description
    about.html Line 14 debugged Handles backend routing to serve about.html when page is requested.

E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.
    BootStrapData.java Line 62-68 Added Outsourced part 1 Candle Wick, setCompanyName("Amber and Ember" assigns supplier, setInv(50) sets inventory to 50 units setPrice(1.99) sets price to $1.99, setMinInv(5), setMaxInv(100) sets minimum and maximum inventory to 5 and 100. outsourcedPartRepository.save(op1) saves product tp inventory
    BootStrapData.java Line 70-76 Added Outsourced part 2 Glass Jar - setCompanyName("Wick & Glow") assigns supplier, setInv(50) sets inventory to 50 units setPrice(1.99) sets price to $2.99, setMinInv(5), setMaxInv(100) sets minimum and maximum inventory to 5 and 100. outsourcedPartRepository.save(op2) saves product tp inventory
    BootStrapData.java Line 79-84 Added Inhouse part 1 Candle Warmer - setInv() sets inventory to 59, setMinInv(5) and setMaxInv(100) sets inventory to 5 minimum and 100 maximum, setPrice() is set to $24.99 and inhousePartRepository.save(ip1) saves item to inventory
    BootStrapData.java Line 86-91 Added Inhouse part 2 Wick Trimmer setInv() sets inventory to 50, setMinInv(5) and setMaxInv(100) sets inventory to 5 minimum and 100 maximum, setPrice() is set to $2.99 and inhousePartRepository.save(ip2) saves item to inventory
    BootStrapData.java Line 94-99 Added Inhouse part 3 Tealight Holder setInv() sets inventory to 50, setMinInv(5) and setMaxInv(100) sets inventory to 5 minimum and 100 maximum, setPrice() is set to $3.99 and inhousePartRepository.save(ip3) saves item to inventory
    BootStrapData.java Line 50 partRepository.count() == 0 Added If statement to ensure parts inventory only is only populated when database is empty, preventing unnecessary duplicate entries each time application runs
    BootStrapData.java Line 101  if (productRepository.count() == 0) Similar to line 50, this ensures product inventory is only populated when database is empty
    BootStrapData.java Lines 102-106 Added products Vanilla candle, Lavender candle, Cafe Candle, Citrus candle, and Mint candles as new products. Set price at $100 each and inventory at 100 each. Each item was saved to inventory
    BootStrapData.java Lines 107-111 Each product saved to inventory using productRepository.save(Candle);

Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.

F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
•  The “Buy Now” button must be next to the buttons that update and delete products.
• The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
•  Display a message that indicates the success or failure of a purchase.

Deleted buyNow Controller and replaced with AddProductController for more structured approach
AddProductController.java Line 176 Added buyProduct controller, handles GET requests to /buyProduct by calling this method
AddProductController.java Line 177 Defines method buyProduct, takes productID as a request parameter
AddProductController.java Line 178 - Retrieves ProductServiceImpl from Spring application
AddProductController.java Line 179 - Retrieves Product from database using productID
AddProductController.java Line 180 - Returns current inventory of selected product
AddProductController.java Line 182 - Checks if the product inventory is 0, returns Failure.html is inventory is 0
AddProductController.java Line 185 - 187 If inventory is greater than 0, decrements inveventory by 1, saved updated inventory to database and returns Success.html
src>main>resources>templates>Failure.html Created Failure.html, displays error message "Purchase was not successful" to customer is inventory is 0
src>main>resources>templates>Success Created Success.html, displays "Purchase was successful" message to customer is inventory is available and purchased


G.  Modify the parts to track maximum and minimum inventory by doing the following:
•  Add additional fields to the part entity for maximum and minimum inventory.
•  Modify the sample inventory to include the maximum and minimum fields.
•  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
•  Rename the file the persistent storage is saved to.
•  Modify the code to enforce that the inventory is between or at the minimum and maximum value.
Mainscreen.html Line 96-97 Added minimum and maximum inventory fields for each individual part
Parts.java Line 33-34 Declares variable to store the minimum inventory value for each part
Parts.java Line 35-36 Declares variable to store the maximum inventory value for each part
Part.java Lines 96-102  Provides getMinInv() and setMinInv() methods to retrieve and modify minInv (minimum inventory) value
Part.java Lines 104-109  Provides getMaxInv() and setMavInv() methods to retrieve and modify maxInv (maximum inventory) value

application.properties line 6 Changed database name to db102Singer_13 to ensure all databases changes are updated and saved without interference from previous values
InhousePartForm.html Line 26-27 Added input field for users to enter minimum inventory for a part
InhousePartForm.html Line 30-21 Added input field for users to enter maximum inventory for a part
InhousePartForm.html Line 16 Added "Name" to field name - displays hint to user of what to add to Name field
InhousePartForm.html Line 21 Added "Inventory" to field name - displays hint to user of what to add to Inventory field
InhousePartForm.html Line 14 Added "Parts ID" to field name - displays hint to user of what to add to Parts ID field
InhousePartForm.html Line 41 Displays Error message if user attempts to exceed max inventory
OuthousePartForm.html Line 43 Displays Error message if user attempts to exceed max inventory



H.  
EnufPartsValidator.Java Line 36-39 Added additional constraints to prevent Product selection from allowing Parts to fall below minimum
EnufPartsValidator.Java Line 36 - Retrieved current inventory level of part, calculates change in inventory for product being updated, ensures it does not fall below minimum allowable inventory
EnufPartsValidator.Java Line 37 - Creates error message explaining to customer why validation failed "Updating product would cause parts to fall below allowed minimum"
EnufPartsValidator.Java Line 39 - Stops validation is product update is invalid due to inevntory dropping below minimum allowed

I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.
PartsTest.java Lines 153 - Declares Test getMaxInv()
PartsTest.java Lines 154 - Defines test method GetMaxInv(), which does not return anything
PartsTest.java Lines 155 - Declares maxInv() variable of 100
PartsTest.java Lines 156 - 157 Calls setMaxInv() on partIn and partOut, with 100 as maximum value
PartsTest.java Lines 158-159 - assertEquals() verifies that getMaxInv() returns maximum value of 100 for partIn and partOut

PartsTest.java Lines 162 - Declares Test getMinInv()
PartsTest.java Lines 163 - Defines test method GetMinInv(), which does not return anything
PartsTest.java Lines 164 - Declares minInv() variable of 5
PartsTest.java Lines 165 - 166 - Calls setMinInv() on partIn and partOut with 5 as minimum value
PartsTest.java Lines 167-168 - assertEquals() verifies that getMinInv() returns the minimum value of 5

J.  Remove the class files for any unused validators in order to clean your code.
src>main>>java>com>example>demo>validators Removed DeletePart validator, which was not used anywhere in project.

K.  Demonstrate professional communication in the content and presentation of your submission.
