# Assignment 10

**Course:** Introduction to Software Engineering
**Author:** Tamar Kilasonia
**Date of completion:** December 17, 2026

The submitted solution is [Assignment_10_Tamar_Kilasonia.pdf](Assignment_10_Tamar_Kilasonia.pdf). This page holds the same answers as text.

| Problem | Topic | Points | Files |
| --- | --- | --- | --- |
| 1 | Design-pattern crossword | 1 | [crossword_solution.png](crossword_solution.png) |
| 2 | JUnit 5 tests for `SortedIntegerList.getElement` | 1 | [junit/](junit/) |
| 3 | Git commands | 2 | [git/commands.sh](git/commands.sh) |

---

## Problem 1: Design-pattern crossword

All ten patterns fit the grid, and every crossing letter matches.

![Completed crossword](crossword_solution.png)

| No. | Direction | Pattern | Clue (short) |
| --- | --- | --- | --- |
| 3 | Across | **Facade** | Uniform interface to the set of interfaces of a subsystem |
| 5 | Across | **Composite** | Clients treat single objects and sets of objects uniformly |
| 7 | Across | **Mediator** | Loose coupling, objects do not reference each other explicitly |
| 9 | Across | **Strategy** | Algorithms vary independently of the clients that use them |
| 10 | Across | **Iterator** | Sequential access to elements without revealing the representation |
| 1 | Down | **Memento** | Capture and externalize the internal state, restore it later |
| 2 | Down | **Visitor** | New operation without changing the classes of the elements |
| 4 | Down | **Adapter** | Converts the interface of a class into the one clients expect |
| 6 | Down | **Prototype** | New objects are created by copying a typical instance |
| 8 | Down | **Observer** | 1-to-n dependency, all dependents are notified of a state change |

---

## Problem 2: JUnit 5

The list holds 100 elements with the values 0..99, so valid positions run from 0 to 99. The parameter `position` is split into three equivalence classes. Each class is tested with one representative value, and every boundary between two classes is tested on both sides.

### Equivalence classes

| Class | Positions | Representative | Boundary values | Expected result |
| --- | --- | --- | --- | --- |
| E1: valid | 0 to 99 | 50 | 0, 1, 98, 99 | the element at that position (equal to the position) |
| E2: invalid, too small | below 0 | -50 | -1, `Integer.MIN_VALUE` | `IndexOutOfBoundsException` |
| E3: invalid, too large | above 99 | 150 | 100, `Integer.MAX_VALUE` | `IndexOutOfBoundsException` |

### Test cases

Exceptions are checked with `assertThrows`. The test fails if no exception or a different one is thrown.

| Test | Method | position | Class | Expected |
| --- | --- | --- | --- | --- |
| T1 | `validPositionInTheMiddle` | 50 | E1, representative | 50 |
| T2 | `lowerBoundFirstElement` | 0 | E1, lower boundary | 0 |
| T3 | `justAboveLowerBound` | 1 | E1, next to boundary | 1 |
| T4 | `justBelowUpperBound` | 98 | E1, next to boundary | 98 |
| T5 | `upperBoundLastElement` | 99 | E1, upper boundary | 99 |
| T6 | `negativePosition` | -50 | E2, representative | `IndexOutOfBoundsException` |
| T7 | `justBelowLowerBound` | -1 | E2, boundary | `IndexOutOfBoundsException` |
| T8 | `smallestPossibleInt` | `Integer.MIN_VALUE` | E2, extreme value | `IndexOutOfBoundsException` |
| T9 | `positionTooLarge` | 150 | E3, representative | `IndexOutOfBoundsException` |
| T10 | `justAboveUpperBound` | 100 | E3, boundary | `IndexOutOfBoundsException` |
| T11 | `largestPossibleInt` | `Integer.MAX_VALUE` | E3, extreme value | `IndexOutOfBoundsException` |

### Code

| File | Content |
| --- | --- |
| [junit/src/test/java/ListTest.java](junit/src/test/java/ListTest.java) | The completed test class (the answer to Problem 2) |
| [junit/src/main/java/SortedIntegerList.java](junit/src/main/java/SortedIntegerList.java) | A simple implementation of the list from the task, so the tests compile and run |
| [junit/pom.xml](junit/pom.xml) | Maven build with JUnit 5 (Jupiter 5.10.2) |

Run the tests (needs Java 17+ and Maven):

```bash
cd Assignment-10/junit
mvn test
```

Expected result: `Tests run: 11, Failures: 0, Errors: 0, Skipped: 0`

---

## Problem 3: Git

All commands after step 1 are run inside the local directory `myproject`. The same list with comments is in [git/commands.sh](git/commands.sh).

| Step | Action | Command |
| --- | --- | --- |
| 1 | Download the whole repository, including the latest version | `git clone https://github.com/myproject`, then `cd myproject` |
| 2 | Start tracking the new file f1 | `git add f1` |
| 3 | Include the new version of f2 in the next snapshot | `git add f2` |
| 4 | Remove f3 from the next snapshot, the earlier snapshots keep it | `git rm f3` |
| 5 | Create the snapshot with the log message | `git commit -m "f1 new, f2 changed, f3 deleted"` |
| 6 | Create the branch testing | `git branch testing` |
| 7 | Switch to the branch testing | `git checkout testing` (or `git switch testing`) |
| 8 | New snapshot on testing with the changed f2 | `git commit -a -m "f2 changed again"` (same as `git add f2` and `git commit -m "f2 changed again"`) |
| 9 | Merge testing with hotfix | `git merge hotfix` (run while testing is checked out) |
| 10 | Upload the master branch to the server | `git push origin master` |

- **Step 8:** `git commit -a` stages every modified file that git already tracks before committing, so f2 does not need a separate `git add`.
- **Step 9:** the merge brings the changes of hotfix into testing. For the other direction: `git checkout hotfix`, then `git merge testing`.
- **Step 10:** `git push origin master` uploads the local master branch, even though testing is checked out at that moment.
