Video Link- https://drive.google.com/file/d/1PwTSpDF6LY88j4YRmAzbugDuvqqfIiy-/view?usp=sharing

Truth Table-
<img width="1033" height="245" alt="image" src="https://github.com/user-attachments/assets/fa13e484-49b8-4a16-a7d7-47d418d1f4df" />

Questions:
.How does this project relate to the Unit 2 test?

This project is based on the Unit 2 FRQ, but I turned the password generator into an interactive game called Password Remix. It uses the same types of skills from the FRQ, including String methods, indexing, object creation, the Scanner, and the Math class. It also allows me to practice if/else statements, nested conditionals, and Boolean expressions. 

What code components are necessary to build the game?

The game uses a Scanner to collect the user's email address and Strings to store the information. It uses indexOf() and substring() to separate the first and last names. String concatenation combines the names to create passwords. Math.random(), type casting (int), and length() are used to generate random password combinations. Finally, if/else-if statements and nested if statements allow the user to select a password and decide whether to keep it.

Where does De Morgan's Law apply to the logic?
De Morgan's Law applies when the program checks if the user has made an invalid password choice. It shows that if Choice 1, Choice 2, and Choice 3 are all false, then none of the available passwords were selected. The expression !(C1 / C2 / C3) can be rewritten as !C1 && !C2 && !C3. This connects to the final else statement in my code which displays "Not a valid choice!" when the user does not enter 1, 2, or 3
