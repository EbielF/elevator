ELEVATOR SIMULATOR - starter project for Advanced Computer Science

Objective - build an elevator simulation program. Learn principles of
object oriented programming and team programming.  Move through phases:
    1 Get the program working with script input (fully character-based)
    2 Add graphics and clickable events
    3 Enable random elevator riders
    4 Simulate actual workday riders

I'd like to see us complete phase 2 before the holiday break.

StdDraw documentation (for graphics):
    https://introcs.cs.princeton.edu/java/stdlib/javadoc/StdDraw.html

The DrawingSandbox class is provided to help us learn about how to use StdDraw.

Who owns which class:
    Elevator.java                          Henry
    Floor.java, CallButton.java            Sahil
    Rider.java, RiderScenario.java         Sahil (phases 3-4)
    Controller.java                        Theo
    BuildingView.java, DrawingSandbox.java Ebiel
    Building.java, *Tester.java            Provided -- do not change (for now)!
    StdDraw.java                           Princeton library -- do not change

To run the whole program: run Building.main. Choose how buttons get
pressed with MODE at the top of Building.java:
    "SCRIPT"  fixed button presses, text output (phase 1)
    "MOUSE"   click the buttons in the window (phase 2)
    "RANDOM"  random riders (phase 3)
    "OFFICE"  workday riders (phase 4)

To check your own class by itself: run your specific tester's main.
    Elevator.java                ElevatorTester
    Floor.java, CallButton.java  FloorTester
    Controller.java              ControllerTester (needs Floor, CallButton and
                                 the simple Elevator methods working first)
    BuildingView.java            ClickTester

The starter code compiles and runs as-is: in SCRIPT mode every tick just
prints WAIT until the team fills in the TODOs.

Consult with your team before changing anything that affects how the "outside world"
communicates with your class.
