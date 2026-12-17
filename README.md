# 20 Questions — Learning Binary Decision Tree

Name: [Ava Peiser]  
Partner (if applicable): [name or none]

## Project overview
Briefly describe the goal of your game and the data structure it uses.
The goal of the game is to guess an object the user is thinking of by asking a series of yes/no questions. The game uses a binary decision tree data structure, where each node represents a question, and the leaves represent possible answers (objects). The tree is traversed based on the user's responses, and if the game fails to guess correctly, it learns from the user's input by adding new questions and answers to the tree.

## How to run
From this folder:
```bash
javac QuestionNode.java QuestionTree.java QuestionMain.java
java QuestionMain
```
Use `java QuestionMain data/other-knowledge.txt` to choose another save file.
The game saves `data/questions.txt` after **every** round and loads it when launched again.

### Protecting your test data
Save a backup of `data/questions.txt` **before** you begin experimenting with
new answers or extensions. To reset the original game, **exit the program**
and replace `data/questions.txt` with exactly these two lines:
```text
A:
computer
```
Then restart. Do not edit the file while the game is running, because its next
automatic save will overwrite your changes. Keep your **final learned tree**
(with at least three answer leaves) in your submitted repository.

## Core algorithm explanation
Explain how you (1) traverse the YES/NO branches, (2) use the
question node returned by `learn(oldLeaf)` to replace a leaf at root or via
its parent, and (3) save nodes in preorder using `Stack<QuestionNode>`.

I traverse the YES/NO branches by checking the user's response to each question. If the user answers "yes," I move to the left child of the current node; if they answer "no," I move to the right child. This continues until I reach a leaf node, which represents a possible answer.


## Testing performed
List at least FIVE actual manual tests, what you expected, and what happened.
Include these critical cases: replacing the root, replacing a YES-side leaf,
replacing a NO-side leaf, and restarting to check persistence.

5 manual tests performed:
1. Test replacing the root:
   - Expected: The game should learn a new question and answer, replacing the root node.
   - Actual: The game successfully replaced the root node with a new question and answer.
2. Test replacing a YES-side leaf:
   - Expected: The game should learn a new question and answer, replacing the YES-side leaf.
   - Actual: The game successfully replaced the YES-side leaf with a new question and answer.  
3. Test replacing a NO-side leaf:
   - Expected: The game should learn a new question and answer, replacing the NO-side leaf.
   - Actual: The game successfully replaced the NO-side leaf with a new question and answer.
4. Test restarting to check persistence:
   - Expected: The game should load the previously saved tree and continue from where it left off.
   - Actual: The game successfully loaded the saved tree and continued from the last state.
5. Test guessing an object:
   - Expected: The game should correctly guess the object based on the user's answers.
   - Actual: The game correctly guessed the object based on the user's answers given that the object was in the database.

## Extension (5 points)
Name the extension, explain why it is meaningful, identify any additional
files or methods changed, and describe how you tested it. Early finishers and
partners may choose a more ambitious feature or combine related improvements.
Cosmetic changes or recursive saving alone do not earn the full 5 points.

The extention I chose to complete was Persisted game analytics
- record attempts, successful guesses, and questions per round in a separate file; show summaries across sessions.
- This extension is meaningful because it allows players to track their performance and see how the game improves over time. It also provides insights into the game's learning process and how many questions are typically needed to guess correctly.
- I added a new file called `GameAnalytics.java` to handle the recording and summarizing of game statistics. I changed the `QuestionMain.java` file to include calls to the analytics methods after each round. I tested this extension by playing multiple rounds of the game, checking that the statistics were correctly recorded and displayed at the end of each session.



## Contributions (if partnered)
State what each partner implemented or tested. Both partners must understand
all parts of the completed game.

## Sources and academic integrity
Cite any permitted outside resources. Your code must be your own except for
provided starter code; AI-generated code and previously completed projects
are not permitted.

For lines 66-72 I used the built in AI to logic check my work and shorten the path I took to code this aspect of the game
For lines 11-121 in GameAnalytics.java I used the built in AI to logic check my work and shorten the path I took to code this aspect of the game
