# Banking System (Assignment 2)

## Student Information

**Name:** Muratova Albina
**Group:** SE-2511

---

##  Project Description

This project simulates a simple banking system using **logical and physical data structures in Java**.

The program demonstrates how different data structures are used in real-life banking operations such as:

* Account management
* Transactions
* Queues for requests
* History tracking

---

## Data Structures Used

* **LinkedList** → to store bank accounts
* **Stack (LIFO)** → for transaction history
* **Queue (FIFO)** → for bill payments and account requests
* **Array** → for storing predefined accounts

---

## Part 1 – Logical Data Structures

### Task 1: Bank Account Storage (LinkedList)

* Created `BankAccount` class with:

  * accountNumber
  * username
  * balance
* Implemented:

  * Add account
  * Display accounts
  * Search by username

 Screenshot:
<img width="1383" height="1073" alt="Снимок экрана (752)" src="https://github.com/user-attachments/assets/e0db2198-d75b-465a-8df9-1eef04663a31" />
<img width="1213" height="1073" alt="Снимок экрана (755)" src="https://github.com/user-attachments/assets/d93fd7c6-eb4f-4a56-bfbd-8382ab9a7840" />
<img width="1403" height="1076" alt="Снимок экрана (754)" src="https://github.com/user-attachments/assets/dfe444b3-2276-40ad-a4df-9ccf2563eb47" />
<img width="1453" height="1083" alt="Снимок экрана (753)" src="https://github.com/user-attachments/assets/6fece0c7-75a1-4dcb-947d-4da1120109c0" />

---

###  Task 2: Deposit & Withdraw

* Added functionality:

  * Deposit money
  * Withdraw money
  * Update balance

 Screenshot:
<img width="1367" height="1087" alt="Снимок экрана (756)" src="https://github.com/user-attachments/assets/40900a9d-ebce-4f6d-ba41-7988ece6e8a0" />
<img width="1176" height="1112" alt="Снимок экрана (758)" src="https://github.com/user-attachments/assets/10ac0113-037c-4f7b-9643-79c7e00f3bf3" />
<img width="1390" height="1101" alt="Снимок экрана (757)" src="https://github.com/user-attachments/assets/3fb937c3-f5ce-4537-b2e3-516f089886ee" />

---

###  Task 3: Transaction History (Stack)

* Used **Stack<String>**
* Features:

  * Add transaction
  * Undo last transaction (pop)
  * View last transaction (peek)

 Screenshot:
<img width="1282" height="1089" alt="Снимок экрана (759)" src="https://github.com/user-attachments/assets/7c507283-4293-4bb1-801b-2d6fd2448240" />
<img width="1268" height="1095" alt="Снимок экрана (761)" src="https://github.com/user-attachments/assets/05e7b402-e8eb-43a4-abc8-a9d607941e2b" />
<img width="1204" height="1116" alt="Снимок экрана (760)" src="https://github.com/user-attachments/assets/038e82f2-95f6-46bf-a95d-291baec466cd" />

---

###  Task 4: Bill Payment Queue (Queue)

* Implemented queue for bill payments
* Features:

  * Add bill
  * Process bill
  * Display queue

 Screenshot:
<img width="1316" height="1122" alt="Снимок экрана (771)" src="https://github.com/user-attachments/assets/311e5ab0-61e9-4bbf-a9a8-1e41576dbd20" />
 
---

###  Task 5: Account Opening Queue

* Queue for account requests
* Admin processes requests → moved to LinkedList

 Screenshot:
<img width="1252" height="1104" alt="Снимок экрана (762)" src="https://github.com/user-attachments/assets/0cef978f-1ad5-40ac-9476-06389e816a30" />
<img width="1286" height="1080" alt="Снимок экрана (764)" src="https://github.com/user-attachments/assets/56e2c1b8-fc2e-431f-89df-46b1094c1b5c" />
<img width="1409" height="1107" alt="Снимок экрана (763)" src="https://github.com/user-attachments/assets/3372ac50-7c37-4e36-bff7-d7ba30faa09d" />

---

##  Part 2 – Physical Data Structures

###  Task 6: Array Storage

* Created array of 3 predefined accounts
* Displayed stored accounts

 Screenshot:
<img width="1384" height="1086" alt="Снимок экрана (765)" src="https://github.com/user-attachments/assets/fde109b7-c41d-4286-a0ae-b28d32ab597c" />

---

##  Part 3 – Mini Banking Menu

### Features:

* **Bank Menu**

  * Request account
  * Deposit / Withdraw

* **ATM Menu**

  * Balance check
  * Withdraw

* **Admin Menu**

  * Process account requests
  * View bill queue

 Screenshot:
<img width="1920" height="1200" alt="Снимок экрана (766)" src="https://github.com/user-attachments/assets/181f8a94-bb91-4fb6-83f8-5dc79c9cefaf" />
<img width="1920" height="1200" alt="Снимок экрана (768)" src="https://github.com/user-attachments/assets/cfa1a729-2179-44f2-85a2-75b379d9f4ac" />
<img width="1920" height="1200" alt="Снимок экрана (767)" src="https://github.com/user-attachments/assets/ecb33ccb-327f-4f46-bcd3-3818b26e58a9" />
<img width="1920" height="1200" alt="Снимок экрана (770)" src="https://github.com/user-attachments/assets/db1e8353-f228-4c97-a65c-f4990defc781" />
<img width="1920" height="1200" alt="Снимок экрана (769)" src="https://github.com/user-attachments/assets/93c2d5f3-d96e-4e7f-8508-b24896d237a5" />

---

## Conclusion

This project helped me understand:

* Difference between logical and physical data structures
* How LinkedList, Stack, Queue, and Array work in real applications
* How memory organization affects program behavior

