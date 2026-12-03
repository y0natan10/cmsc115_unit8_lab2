# Reflection – AI Number Program Lab

## GitHub Repo

URL for your Unit 8 Lab 2 GitHub repo:
https://github.com/y0natan10/cmsc115_unit8_lab2

## Iteration 1

What the AI code does:
it takes in an array called values
if values is null or length is 0, throw IllegalArgumentException

it then iterates through the array to find and return the max value


Tests passed/failed:
the test involving an empty array failed, all other tests passed

What surprised you:
the prompt provided by the assignment gives the AI no context, 
and yet it still managed to pass most test cases

Commit message:
Iteration 1: 3/4 tests passed

---

## Iteration 2

What changed:
AI created a new method called findLargest, 
which is called by findResult, 
which is called in the main method.

What improved:
the general organization slightly improved, 
as there is now a clearly named method to find the largest value in an array.

What still failed and why:
the test involving an array of length 0 still fails, 
since the AI doesn't know what the test case needs.

Commit message:
Iteration 2: largest value implementation

---

## Iteration 3

Final behavior:
all tests passed

What was fixed: 
main change was the seperation of the null check and the length being 0 check.
if array is null, throw an error.
if the array is 0 length, return Integer.MIN_VALUE instead of throwing an error

What you learned:
while AI is near perfect for small tasks,
it needs as much context information as possible in order to what we want.
Also, it would be significantly faster to do tasks that you know how to do yourself

Commit message:
Iteration 3: final version passing all tests

---

## Final Reflection

- How did AI responses change across prompts?
- How did testing affect your changes?
- What did version control help you understand?