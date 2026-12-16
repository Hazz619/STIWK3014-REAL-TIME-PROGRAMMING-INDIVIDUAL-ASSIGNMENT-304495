<img src="img.png">

STIWK3014 REAL-TIME PROGRAMMING

Individual Assignment (20%)

Learning Outcome:
Students will demonstrate the use of Concurrent Collections (List, Set, Map, Queue) and Parallel Streams, including the application of their core methods in a realistic university registration scenario.
Title: University Course Registration System using Concurrent Collections and Paral lel Streams

Scenario
During the add/drop period, the university experiences a high volume of registi'ation activities, with approximately 5,000 students accessing the system simultaneously to add, drop, or update their course enrollments. To maintain system efficiency and i'esponsiveness, the university plans to utilize Java's Concurrent Collections and Pai'allel Streams for processing i'egistration data. 
As a software developer, you are requii'ed to develop a Java application that manages course i'egistration recoi'ds and pei’foi’ins concurrent data analysis using these technologies.
Task 1: Concurrent List (4 Marks)
« Using CopyOnWriteArrayList, perform the following:
«  Add at least 50 course registration records.
«  Display all registration records.
«  Display the total number of registration requests.
«  Check whether a specific course exists in the list.
«  Retrieve and display the registration record at index position 10.

Methods: add(), size(), contains(), get() Questions:
1.	Why is CopyOnWriteArrayL ist suitable for concurrent environments?

Because it is thread-safe. When there is any modification, it will create a copy of the underlying array, this makes multiple threads to read the list safely while the other threaddo the modification without any concurrency issues. CopyOnWriteArrayList is also suitable when read operations occure more frequently than write operations.

2.	What happens if two students register for the same course?

Both registration records will be stored in the list because CopyOnWriteArrayList allow for duplicate entries. Hence, multiple students can regiser for the same course without overwrite each other’s registration records.

3.	Does a List allow duplicate entries? Expla in.

Yes it does allow. Because elements is stored based on their index positions. The same course code can appear multiple times because it is saved and recognized from their respective index


 Task 2: Concurrent Set (4 Marks)
«  Using a Concurrent Set:
«  Add course codes into the Set.
«  Attempt to add duplicate course codes.
« Display all unique course codes.
«  Check whether a course code exists.
« Remove one course code.
Methods: add(), conta ins(), remove(), size() Questions:
4.	Why are duplicate course codes not stored?
Because this task use Set. Set only allows unique elements, When existing course code is added again, the add() method will return false Boolean, and the duplicate element will not be stored and inserted again

5.	What is the difference between List and Set?

i)	List allows for duplicate elemetns while Set not
ii)	Llist maintains positional order while Set depends on the implementation
iii)	List element can be accessed using an index while Set elements cannot
iv)	List suitable for storing all registration records while Set is Suitable for storing unique course codes

6.	When would a Set be more appropriate than a List?

Set would be more appropriate for a data that have a unique name or ID that can’t be duplicate.
 For instance in this example it is the course code. While List is suitable for wider variety of data that can be duplicate


 
Task3: Concurrent Map (6 Marks)
       Using ConcurrentHashMap:
•	Add at least 50 student-course records.
•	Retrieve the course registered by a specific student.
•	Update the course of a student.
•	Check whether a student ID exists.
•	Remove a student registration.
•	Display all registrations.

Methods: put(), get(), replace(), containsKey(), remove() Questions:
7.	Why is Map suitable for storing student registration records?

Because it stores data in key-value pairs. In this case, student can have their own ID which is their key and then their course code as their value. This allows for CRUD operation to be done efficiently just by searching the student ID to manipulate the values.

8.	What happens if the same Student ID is inserted twice?

Map doesn’t allow duplicate Keys, so different ID will be replaced their values with the new one.

9.	Explain the difference between a key and a value.
Key is unique identifier to retrive a specific record in map, including their value. While value is just the data stored inside that key. 

Task 4: Concurrent Queue (3 Marks)
•	Using ConcurrentL inkedQueue:
•	Add registration requests into the queue.
•	Display the first request waiting to be processed.
•	Process and remove requests one by one.
•	Contin ue processing until the queue is empty.

Methods: offer(), peek(), poll(), isEmpty() Questions:
10.	Why is Queue suitable for processing registration requests?

Because Queue using the concept of FIFO (First in, first out). It is especially suitable here because for registration it is needed to be processes based on arrival order.

11.	Explain FIFO.

FIFO stands for First in, First out. It means that first element inserted into the queue will be the first element that is processed and removed. For this case example, Let student B register after student A register, registration from student A will be processed and finish first before student B registration

12.	What is the difference between peek() and poll()?
i)	Peek() Retrieves the first element in the queue while poll() Retrieves first element in the queue
ii)	Peek(0 does not remove the element while poll() removes the element from the queue
iii)	Peek() used to view the next registration request while poll() used to retrieve and remove the next reegistration reequest

Task 5: Parallel Stream Analysis (3 Marks)
•	Using the registration data created in Task 3:
•	Count the number of students registered for each course.
•	Identify the most popular course.
•	Display thread names used during processing.
•	Methods: parallelstream(), forEach(), filter(), count() Questions:
13.	What is the purpose of Parallel Stream?

To process multiple elements of a collection simultaneously using multiple threads. It improves processing efficiency by dividing a large task into smaller task that can be executed in parallel throughout different threads.
In this System, parallel stream can be used to count student registration and identify the most popular course.

14.	What is the difference between stream() and parallelstream()?

i)	stream() processes elements sequentially by default whle parallelStream() Processes elements ini parallel when possible
ii)	stream() suitable for smaller or simpler task while parallelStream() suitable for larger, independent processing task.
iii)	Stream() Is easier to predict processing order while parallelStream() processing order is not guaranteed by default.

15.	Why might Parallel Stream improve performance when processing 5,000 student registrations?

because 5000 student registrations can be divided into smaller groups and processes simultaneously using multiple CPU cores. This can reduce processing time when performing operations like counting, filtering and identifying course for each individual 5000 registrations. But all of this only can happen if there’s available CPU cores and there’s enough parallel processing overhead and workload.


DOCUMENTS MUST BE SUBMITTED:
Platform:
1.	UUM Online Learning — Answer sheet of Individual Assignment.
2.	GitHub Repositories — Upload the file of coding development and share the URL/repositories.
https://github.com/Hazz619/STIWK3014-REAL-TIME-PROGRAMMING-INDIVIDUAL-ASSIGNMENT-304495.git
