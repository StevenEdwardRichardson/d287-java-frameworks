# D287 – Java Frameworks (ALN2 Task 1)
## Web-Based Spring Inventory Application — JHS Pedals Inventory

## Git Repository
Repository URL: https://gitlab.com/wgu-gitlab-environment/student-repos/sricha92/d287-java-frameworks.git

## Customer Overview
This project customizes the provided Spring inventory application for **JHS Pedals**, a guitar effects pedal company.
- **Products** represent pedal models (finished goods).
- **Parts** represent components and accessories used to build or support products.

---

# Requirements C–J: Change Log (Prompt + File + Line Numbers + Change)

## C. Customize the HTML user interface for the customer’s application
**Prompt:** Customize the HTML user interface. The interface must include the shop name, product names, and part names.  
**File(s):**
- `src/main/resources/templates/mainscreen.html` (see main page header and both tables)  
  **Change:** Updated the main screen branding for “JHS Pedals” while preserving the existing UI elements. Confirmed product and part tables display item names.

---

## D. Add an “About” page with navigation to and from the main screen
**Prompt:** Add an About page describing the customer’s company and include navigation to/from the About page and main screen.  
**File(s):**
- `src/main/resources/templates/about.html` (About page content and navigation link)
- `src/main/java/com/example/demo/controllers/AboutController.java` (About route/controller)
- `src/main/resources/templates/mainscreen.html` (navigation link to About page)
  **Change:** Added an About page describing JHS Pedals and added navigation between the main screen and About page.

---

## E. Add sample inventory (five parts and five products) without overwriting existing database data
**Prompt:** Add sample inventory appropriate for the store (five parts and five products). Do not overwrite existing database data. Only add sample data when both part and product lists are empty.  
**File(s):**
- `src/main/java/com/example/demo/bootstrap/BootStrapData.java` (inventory seed logic)
  **Change:** Added seed data for five parts and five products for JHS Pedals. Implemented a guard condition so seed data runs only when both repositories are empty.

---

## F. Add a “Buy Now” button to the product list
**Prompt:** Add a “Buy Now” button next to update/delete. Decrement product inventory by one when clicked. Do not affect associated part inventory. Display a success/failure message.  
**File(s):**
- `src/main/resources/templates/mainscreen.html` (Buy Now button placement in product table)
- `src/main/java/com/example/demo/controllers/MainScreenController.java` (Buy Now endpoint and messaging)
  **Change:** Added a Buy Now button next to the Update/Delete buttons for products. Implemented inventory decrement on the product only, with user messaging for success and out-of-stock scenarios.

---

## G. Modify parts to track minimum and maximum inventory (and rename persistent storage file)
**Prompt:** Add min/max fields to the part entity; update sample inventory to include min/max; update part forms to set min/max; rename persistent storage file; enforce inventory between or at min/max.  
**File(s):**
- `src/main/java/com/example/demo/domain/Part.java` (min/max fields and accessors)
- `src/main/java/com/example/demo/bootstrap/BootStrapData.java` (seed values include min/max)
- `src/main/resources/templates/InhousePartForm.html` (min/max input fields)
- `src/main/resources/templates/OutsourcedPartForm.html` (min/max input fields)
- `src/main/resources/application.properties` (H2 persistent file name)
  **Change:** Added `minInv` and `maxInv` fields to the Part entity and updated inventory seed data to populate them. Added form inputs so users can set min/max. Renamed the H2 persistent storage file in `application.properties`. Enforced valid inventory bounds through controller validation.

---

## H. Add validation and error messages for min/max inventory rules
**Prompt:** Display error messages for:
1) Low inventory when adding/updating parts if inventory < minimum.
2) Low inventory when adding/updating products would lower part inventory below minimum.
3) High inventory when adding/updating parts if inventory > maximum.  
   **File(s):**
- `src/main/java/com/example/demo/controllers/AddInhousePartController.java` (part min/max validation + messages)
- `src/main/java/com/example/demo/controllers/AddOutsourcedPartController.java` (part min/max validation + messages)
- `src/main/java/com/example/demo/controllers/AddProductController.java` (product update validation to protect part minimum inventory)
- `src/main/resources/templates/InhousePartForm.html` (error display for fields)
- `src/main/resources/templates/OutsourcedPartForm.html` (error display for fields)
- `src/main/resources/templates/productForm.html` (error display)
  **Change:** Implemented validation that prevents saving parts with inventory below `minInv` or above `maxInv`, with appropriate error messages. Implemented validation that prevents increasing product inventory if doing so would drop an associated part below its minimum inventory.

---

## I. Add at least two unit tests for min/max fields to PartTest
**Prompt:** Add at least two functional unit tests for min/max fields in PartTest.  
**File(s):**
- `src/test/java/com/example/demo/domain/PartTest.java` (min/max getter/setter unit tests)
  **Change:** Added unit tests verifying getter/setter behavior for `minInv` and `maxInv` on both InhousePart and OutsourcedPart.

---

## J. Remove unused validator classes to clean the code
**Prompt:** Remove the class files for any unused validators.  
**File(s) Removed:**
- `src/main/java/com/example/demo/validators/DeletePartValidator.java`
- `src/main/java/com/example/demo/validators/EnufPartsValidator.java`
- `src/main/java/com/example/demo/validators/PriceProductValidator.java`
- `src/main/java/com/example/demo/validators/ValidDeletePart.java`
- `src/main/java/com/example/demo/validators/ValidEnufParts.java`
- `src/main/java/com/example/demo/validators/ValidProductPrice.java`
  **File(s) Updated:**
- `src/main/java/com/example/demo/domain/Part.java` (removed unused validator references/imports)
- `src/main/java/com/example/demo/domain/Product.java` (restored required imports and removed unused validator references)
  **Change:** Removed unused validator source files and updated domain classes to remove references so the application compiles and tests execute successfully.
