
Kyle Eberhart -- 
Online, asynch section.

1. Multiple Choice (2%)
   A game has the condition: numberOfPoints <= 570
   Perform boundary analysis. 
    What are the on/off points? Choose one and justify.

Answer: A (On = 570 , Off = 571)
Reason - 
    570 is on point by definition. It is the boundary of the value in which it still holds (true).
    Anything less than 570 is no longer the boundary, and anything greater than 570 is outside of boundary.
    571 is off point by definition. It is the nearest value just outside the boundary that is false. Anything greater than 
    571 is not nearest value, and any integer less than 571 is no longer false.


2. Short Answer (1%)
   Perform boundary analysis on x == 10 . What are the on/off points? Explain briefly.

Answer: On point = 10. Off points = (9 , 11).
Reason - 
    x == 10 demands that the point must be 10. 
    Due to equality there are 2 off points, one on each end of the boundary. 
    Closest value below point is 9, closest value above 10 is 11. 

3. Short Answer (2%)
   Postal codes in some imaginary countries are always composed of four numbers and two
   letters: for example, 2628CD (2%)
   Numbers in [1000, 4000]
   Letters in [C, M]
   Consider a program that receives two inputs; an integer (for the four numbers) and a string
   (for the two letters) and returns true (valid postal code) or false (invalid postal code)
   The boundaries for this program appear to be straightforward:
   Assumed boundaries:
   A. < 1000 : invalid
   B. [1000, 4000] : valid
   C. > 4000 : invalid
   D. [A, B] : invalid
   E. [C, M] : valid
   F. [N, Z] : invalid
   Task: Based on what you as a tester assume about the program, what other corner or
   boundary cases can you come up with? Describe these cases and how they may exercise the
   program based on your assumptions

Answer: 
As a tester I can derive other boundaries from the assumed boundaries stated in the problem.
Valid postal code int input must be between 1000 and 4000, therefore must be 4 digits.
Any integer input that is not 4 digits is invalid.

The 2 letter string input is more difficult to derive clear boundaries, however, I can be certain that input must be 2 letters exactly.
Any String input with < 2 values or > 2 values is invalid.
This includes null value check and empty string.
From our assumed boundaries we can also derive that string input must be alphabetical,
if string input is numerical or any other kind of character, it is invalid. 



PART 2 - Specification Based Testing.

1. Read.
2. Identify input partition & boundary for each parameter:
   a. Individual input?
   Answer: (same for left and right).
    - Null
    Partition: null
    Boundary: null vs non-null
    Expected: if either is null, then return null.
   
    - Empty list (represented by 0)
    Partition: []
    Boundary: empty vs size 1
    Example boundary values: [], [0]
   
    - Valid digit lists (e.g. all elements are [0..9])
    Partition: all digits are valid
    Boundaries: 0 and 9
    Boundary on length: size 1 vs. size > 1
    examples: [0], [9], [1,2,3] , [0,0,7]

    - Invalid digit lists (any element outside of [0..9])
    Partition: lists contains one invalid digit.
    Boundaries: -1 , 10 (off point)
    Example: [-1],[10], [1,10,3].
    
    
   b. Combination of input?
    - Null
   (any input, null) -> null.

    - Empty / zero
   ([],[]) -> 0 + 0
   ([],[valid]) ([valid],[]) -> 0 + N
    
    - Length of combinations
    same: [1,2] + [3,4]
    different: [1,2,3] + [4,5]

    - Carrying digits
    No need to carry : [1,2] + [3,4] = [4,6]
    Carry last digit: [0,9] + [0,1] = [0,10]
    Carry needed with different lengths: [9,5] + [0,7]

    - Invalid digit
    (left or right)
    (any valid + invalid) -> invalid.


   c. Output?
       - Null
        Occurs: when either input is null

        - [0]
        Occurs: when both inputs are empty or sum is actually 0.

        - Normal expected sum
        Occurs: when all input is valid e.g. [1,2] + [3,4] = [4,6]
        
        - Sum creates new most significant digit
        Occurs: when carry is needed.
        e.g. 9 + 1 = 10 -> [1,0]

        - Leading zeroes removed. 
        Occurs: when input starts with at least one 0 and needs to be pruned. 
        e.g. [0,0,1] + [0] -> [1]

        - exceptions (throws IllegalArgurmentException)
        Occurs: when any invalid digit is input
        

3. See test file

PART 3 : Bug Check
    After writing and running your tests for NumberUtils.java :
    Question: Does the program have a bug?

    If yes, describe the bug by describing the expected behavior (with reference to your
    spec/assumptions) vs actual behavior?
    
    Yes, the program does have a bug. 
    In the specs, empty list [] represents the value 0.
    So, [] + [] should = [0].
    However, the program returns " [] ".
    Thus, the method represents value 0 inconsistently, which violates the stated assumption. 
    There is a mismatch between the specs and implementation. 


