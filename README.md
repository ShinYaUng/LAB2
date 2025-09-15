---

# 💳 ATM System (Java OOP Project)

โปรเจกต์นี้เป็นการจำลองระบบ **ATM (Automated Teller Machine)** พัฒนาด้วยภาษา **Java** โดยใช้หลักการ **Object-Oriented Programming (OOP)** เพื่อจัดการข้อมูลผู้ใช้ บัญชี และธุรกรรมต่างๆ อย่างเป็นระบบ

---

## 🚀 Features (คุณสมบัติเด่น)

* 🔑 ระบบล็อกอิน (Login) ของ **Manager** และ **Account**
* 👤 จัดการผู้ใช้ผ่าน **Person class**
* 💰 ฝากเงิน / ถอนเงิน / ตรวจสอบยอดเงินคงเหลือ
* 📝 บันทึกการทำธุรกรรม
* 🛠️ ออกแบบด้วย **Interface (ATMAction.java)** เพื่อรองรับการขยายฟังก์ชันในอนาคต
* 📦 แยกโครงสร้างไฟล์เป็น Class ชัดเจน

  * `Account.java` → จัดการบัญชี
  * `ATMAction.java` → Interface ฟังก์ชัน ATM
  * `ATMSystem.java` → Main program
  * `Manager.java` → จัดการระบบโดยผู้ดูแล
  * `Person.java` → ข้อมูลส่วนบุคคล

---

## 📂 Project Structure

```
ATM-System/
│── Account.java     # จัดการข้อมูลบัญชี
│── ATMAction.java   # Interface ฟังก์ชัน ATM
│── ATMSystem.java   # Main program (จุดเริ่มต้นรัน)
│── Manager.java     # ผู้จัดการระบบ ATM
│── Person.java      # คลาสผู้ใช้ทั่วไป
│── README.md        # คู่มือโปรเจกต์นี้
```

---

## ⚙️ Installation & Run

1. Clone โปรเจกต์:

   ```bash
   git clone https://github.com/username/ATM-System.git
   cd ATM-System
   ```

2. Compile ไฟล์ Java:

   ```bash
   javac *.java
   ```

3. Run โปรแกรม:

   ```bash
   java ATMSystem
   ```

---

## 🎯 Example (ตัวอย่างการใช้งาน)

* **เข้าสู่ระบบ**
  ผู้ใช้ป้อน Username & Password
* **เลือกทำรายการ**

  * ตรวจสอบยอดเงิน
  * ฝากเงิน
  * ถอนเงิน
* **Manager**

  * จัดการบัญชีผู้ใช้
  * ดูประวัติธุรกรรม

---

## 🛠️ Technologies

* **Java SE (JDK 8+)**
* **OOP Concepts**: Inheritance, Encapsulation, Polymorphism, Interface

---
