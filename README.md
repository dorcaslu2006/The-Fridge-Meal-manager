
# The Fridge / Meal Manager

## Project Description

The Fridge/Meal Manager is an application that allows users to **organize their daily meals, fridge and grocery bills**. It keeps track of user's ingredients' quantities.  Meals could be planed base on preferences of family members, available ingredients or estimated time for cooking. Other possible features include tracking grocery shops, updating the fridge status and amount spent on grocery every month.  

This application is **friendly to all users, mainly who cooks**, for themselves or family, but would like a more convenient and easy way to have grocery tracked and meals planed for them. As someone who cooks as a hobby, I often find satisfaction in the process. Having freshly made meals served on the dinning table is both healthy and a great way to recharge and bound with my family members. However, it comes with many things that I prefer not to deal with:  

- *what to have for lunch/dinner*  
- *rotten food in the fridge due to "over grocering"*  
- *tracking grocery bills*  

With all the above, I believe this project is an awesome approach to real life events which I deeply relate to.  

## User Stories  

- As a user, I want to be able to add food to the fridge and specify the name and quantity.  
- As a user, I want to be able to view the list of food in my fridge.  
- As a user, I want to be able to add family members.  
- As a user, I want to be able to add preferences/allergies for family members.  
- As a user, I want to be able to add dishes to my meal collection and specify the name, preparation time and list of ingredients.  
- As a user, I want to be able to remove dishes from my meal collection.  
- As a user, I want to be able to view my meal collection.  
- As a user, I want to be able to mark a dish as favourite.  
- As a user, I want to be able to filter dishes base on preferences, things in the fridge or the amount of time I have for cooking.  
- As a user, I want to be able to update food in the fridge if used for a meal.  
- As a user, I want to be able to view a grocery list for planed meal.  
- As a user, I want to be able to record my monthly spent on grocery.  
- As a user, I want to be able to see my list of spending on grocery and the average.  
- As a user, I want to be able to get alerted when my spent is >= my monthly budget.  
- As a user, I want to be given the option to save all of my application status to device.  
- As a user, I want to be given the option to load all of my application status from device.  

## Instructions for End User  

1. To view all the ingredients in the ingredient list (fridge), select the menu item labelled "View Ingredients". Then you'll see a list of the current recorded ingredients.  

2. You can generate the first required action related to the user story "adding multiple Xs to a Y" by adding an ingredient to the ingredient list (fridge). First click the "View Ingredients" button on the home page. Then select "Add" at the bottom right of the window. Enter the ingredient name, category and quantity and press "OK".  

3. You can generate the second required action related to the user story "adding multiple Xs to a Y" by filtering ingredients by category. First click the "View Ingredients" button on the home page. Then enter the category you would like to see in the text box at the bottom of the page. Then press "Filter" to see a list of ingredients that belong to the category. To review all the ingredients, press "Filter" with empty text box.  

4. You can locate my visual component by the display of gif image when user adds an ingredient.  

5. You can save the state of my application by clicking the "Save Data" button on the home page. Then a window will say "Data saved!". Press "phew, all saved" button to return to home page.  

6. You can reload the state of my application by clicking the "Load Data" button on the home page. Then a window will say "Data loaded!". Press "ready to organize" button to return to home page.  

## Phase 4: Task 2  

Sun Mar 30 17:53:49 PDT 2025
New ingredients added to fridge!
Sun Mar 30 17:53:56 PDT 2025
New ingredients added to fridge!
Sun Mar 30 17:53:59 PDT 2025
Ingredients filtered by category!
Sun Mar 30 17:54:03 PDT 2025
New ingredients added to fridge!
Sun Mar 30 17:54:08 PDT 2025
Ingredients filtered by category!

## Phase 4: Task 3

Looking at my UML diagram, I believe refactoring unnecessary fields would improve clarity of my design. For example, some fields aren't as significant in purpose, since they might've been used once and never modified again. I noticed some duplicated codes, which I would like to make helper methods to reduce that. This also relates to pre-designing/planning before actual coding. If more planning was done previously, I would have a better idea of what's needed and what might be needed multiple times. Lastly, I would consider updating implementation of the "updateIngredients()" method in the Ingredients class. Instead of adding a list of ingredients at once, adding ingredients one at a time is more suitable. The method could then be used by other methods that also wish to add ingredients, but only requires a single ingredient to be added.