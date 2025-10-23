How did you implement event handling for user actions?
  -I first created a button component with adding an id to it to make sure it will have an identifier. On my Main Activity kotlin file,
  I called the id of the button and placed it inside the "submitButton" variable and I used that variable to attach the onClick event listener.
  I then created the if and try-catch conditions when the button is pressed.

What techniques ensured smooth and stable interaction
  -I used toast to make sure that the error messages wont override the Text View that displays the output. I then placed my input, output, and submit
  forms inside the Linear Layout (which is inside the Constraint Layout) to ensure form responsiveness.

What improvements would you add in future versions
  -I would like to integrate a more filtered text input. For example, when someone inputted an inappropriate name, the system will give a toast message
  that the input is not allowed. More validation options and overall design enhancements like shadows and borders.
