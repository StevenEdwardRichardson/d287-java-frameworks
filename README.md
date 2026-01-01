# D287 – Java Frameworks (Task 1) — JHS Pedals Inventory Application

## Git Repository
Repository URL: https://gitlab.com/wgu-gitlab-environment/student-repos/sricha92/d287-java-frameworks.git

## Customer
JHS Pedals — my fav guitar effects pedal company (Products = pedals; Parts = pedal components/accessories..etc..).

# Requirements C–J: Change Log with File + Line Numbers

## C. Customize the HTML user interface for the customer’s application
**Prompt:** Customize the HTML user interface. The interface must include the shop name, the product names, and the names of the parts.  
**File(s):**
- `src/main/resources/templates/mainscreen.html` (lines 1–32)  
  **Change:** Updated the main screen UI branding for “JHS Pedals” and ensured product and part lists display their names in the table outputs.

---

## D. Add an “About” page with navigation to and from the main screen
**Prompt:** Add an About page describing the customer’s company and include navigation to/from the About page and main screen.  
**File(s):**
- `src/main/resources/templates/about.html` (lines 1–200)
- `src/main/java/com/example/demo/controllers/AboutController.java` (lines 1–120)
- `src/main/resources/templates/mainscreen.html` (lines 1-32)  
  **Change:** Added an About page describing JHS Pedals and added navigation links between the main screen and the About page.

---

## E. Add sample inventory (five parts and five products) without overwriting existing database data
**Prompt:** Add a sample inventory appropriate for the store (five parts and five products). Do not overwrite existing database data. Add sample inventory only when both part and product lists are empty.  
**File(s):**
- `src/main/java/com/example/demo/bootstrap/BootStrapData.java` (lines 1–93)  
  **Change:** Added seed data for five parts and five products for JHS Pedals. Implemented a guard so seed data is only inserted when part and product repositories are empty (prevents overwriting existing database data).

---

## F. Add a “Buy Now” button to the product list
**Prompt:** Add a “Buy Now” button next to update/delete. Decrement product inventory by one when clicked. Do not affect associated part inventory. Display a message indicating success or failure of a purchase.  
**File(s):**
- `src/main/resources/templates/mainscreen.html` (lines 1–32)
- `src/main/java/com/example/demo/controllers/MainScreenController.java` (lines 1–85)  
  **Change:** Added “Buy Now” button to each product row next to update/delete. Implemented controller logic to decrement only the product inventory by one, handle out-of-stock failure, and display success/failure messaging.

---

## G. Modify parts to track minimum and maximum inventory (and rename persistent storage file)
**Prompt:** Add min/max fields to the part entity; modify sample inventory to include min/max; update Inhouse/Outsourced part forms to set min/max; rename persistent storage file; enforce inventory between/at min and max.  
**File(s):**
- `src/main/java/com/example/demo/domain/Part.java` (lines 1–56)
- `src/main/java/com/example/demo/bootstrap/BootStrapData.java` (lines 1–93)
- `src/main/resources/templates/InhousePartForm.html` (lines 1–50)
- `src/main/resources/templates/OutsourcedPartForm.html` (lines 1–50)
- `src/main/resources/application.properties` (lines 1–80)  
  **Change:** Added `minInv` and `maxInv` fields to Part. Updated seed data to set min/max values. Added min/max text inputs to both part forms. Renamed the persistent H2 database file in `application.properties`. Added enforcement logic (via controller validation) to keep part inventory within min/max.

---

## H. Add validation and error messages for min/max inventory rules
**Prompt:** Display error messages for:
1) Low inventory when adding/updating parts if inventory < minimum.
2) Low inventory when adding/updating products lowers part inventory below minimum.
3) High inventory when adding/updating parts if inventory > maximum.  
   **File(s):**
- `src/main/java/com/example/demo/controllers/AddInhousePartController.java` (lines 1–74)
- `src/main/java/com/example/demo/controllers/AddOutsourcedPartController.java` (lines 1–74)
- `src/main/java/com/example/demo/controllers/AddProductController.java` (lines 1–226)
- `src/main/resources/templates/InhousePartForm.html` (lines 1–50)
- `src/main/resources/templates/OutsourcedPartForm.html` (lines 1–50)
- `src/main/resources/templates/productForm.html` (lines 1–83)  
  **Change:** Implemented validation that prevents saving a part with inventory below `minInv` or above `maxInv` and displays appropriate form errors. Implemented product update validation to prevent increasing product inventory when doing so would reduce associated part inventory below that part’s `minInv`.

---

## I. Add at least two unit tests for min/max fields to PartTest
**Prompt:** Add at least two functional unit tests for min/max fields in PartTest.  
**File(s):**
- `src/test/java/com/example/demo/domain/PartTest.java` (lines 1–96)  
  **Change:** Added unit tests verifying getter/setter functionality for `minInv` and `maxInv` on both InhousePart and OutsourcedPart.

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
- `src/main/java/com/example/demo/domain/Part.java` (lines 1–56)
- `src/main/java/com/example/demo/domain/Product.java` (lines 1–102)  
  **Change:** Removed unused validator source files and removed/update annotation/import references in the domain classes so the application compiles and tests run successfully.

- 
- // Build verification: mvn test (all tests passing)
