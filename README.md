# 🎓 Kotlin Complete Guide for Android Development

> **دليل شامل للغة Kotlin مع أمثلة عملية وتطبيقات Android**

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9+-purple.svg)](https://kotlinlang.org/)
[![Android](https://img.shields.io/badge/Android-Development-green.svg)](https://developer.android.com/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

---

## 📚 الفهرس | Table of Contents

1. [المفاهيم الأساسية](#1-المفاهيم-الأساسية-basic-concepts)
2. [Functions - الدوال](#2-functions---الدوال)
3. [Control Flow - التحكم في التدفق](#3-control-flow---التحكم-في-التدفق)
4. [Classes & Objects](#4-classes--objects---الكلاسات-والكائنات)
5. [Collections - المجموعات](#5-collections---المجموعات)
6. [Advanced Concepts](#6-advanced-concepts---المفاهيم-المتقدمة)
7. [Best Practices](#-best-practices---أفضل الممارسات)

---

## 1️⃣ المفاهيم الأساسية (Basic Concepts)

### 📌 val vs var

**القاعدة الذهبية:** استخدم `val` دائماً إلا إذا كنت تحتاج لتغيير القيمة

```kotlin
// ✅ val - Immutable (مثل final في Java)
val name = "Ahmed"
// name = "Ali" ❌ خطأ - لا يمكن تعديل val

// ✅ var - Mutable (قابل للتعديل)
var age = 25
age = 26 // ✅ صحيح
```

### 📌 أنواع البيانات (Data Types)

Kotlin يستنتج النوع تلقائياً (Type Inference)

```kotlin
val number: Int = 10           // Integer
val price: Double = 99.99      // Double
val letter: Char = 'A'         // Character
val isActive: Boolean = true   // Boolean
val text: String = "Hello"     // String
```

### 📌 Null Safety 🛡️

**من أقوى ميزات Kotlin - يمنع NullPointerException**

```kotlin
// ❌ Note : لا يقبل null بشكل افتراضي
// var userName: String = null // خطأ

// ✅ Note : إضافة ? للسماح بـ null
var userName: String? = null
userName = "Ali"

// ⚠️ Safe Call (?.)
val length = userName?.length // إذا كان null يرجع null

// ✅ Elvis Operator (?:) - قيمة بديلة
val finalLength = userName?.length ?: 0

// ⚠️ Not-null Assertion (!!) - استخدمه بحذر
// val len = userName!!.length // Exception إذا كان null
```

### 📌 String Templates

```kotlin
val fullName = "Ahmed Ali"
val age = 25

// ✅ استخدام $ للمتغيرات البسيطة
println("Name: $fullName")

// ✅ استخدام ${} للتعبيرات المعقدة
println("Next year: ${age + 1}")
println("Name length: ${fullName.length}")
```

---

## 2️⃣ Functions - الدوال

### 📌 Function Declaration

```kotlin
// ✅ Simple function
fun greet(name: String): String {
    return "Hello, $name"
}

// ✅ Single-Expression Function
fun add(a: Int, b: Int) = a + b
```

### 📌 Default Parameters

```kotlin
fun createUser(
    name: String,
    age: Int = 18,
    isActive: Boolean = true
) {
    println("User: $name, Age: $age, Active: $isActive")
}

// الاستخدام
createUser("Ali")                          // age=18, isActive=true
createUser("Sara", 25)                     // isActive=true
createUser(name = "Ahmed", isActive = false) // Named Arguments
```

### 📌 Extension Functions

**إضافة دوال لأي Class دون تعديله**

```kotlin
// ✅ Note : إضافة دالة لـ String
fun String.addExclamation() = "$this!"

// الاستخدام
val msg = "Hello".addExclamation() // "Hello!"
```

### 📌 Higher-Order Functions & Lambda

```kotlin
// ✅ Note :دالة تستقبل دالة أخرى
fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}

// الاستخدام
val sum = calculate(5, 3) { x, y -> x + y }        // 8
val multiply = calculate(5, 3) { x, y -> x * y }   // 15

// ✅ مع Collections
val numbers = listOf(1, 2, 3, 4, 5)
val doubled = numbers.map { it * 2 } // [2, 4, 6, 8, 10]
```

---

## 3️⃣ Control Flow - التحكم في التدفق

### 📌 if Expression

**if في Kotlin هو Expression (يرجع قيمة)**

```kotlin
fun checkAge(age: Int): String {
    val result = if (age >= 18) "Adult" else "Minor"
    return result
}
```

### 📌 when Expression

**بديل أقوى لـ switch**

```kotlin
fun describeNumber(x: Int): String {
    return when (x) {
        0 -> "Zero"
        1, 2, 3 -> "Small number"
        in 4..10 -> "Medium number"
        else -> "Large number"
    }
}

// ✅ Type checking
fun checkType(obj: Any) {
    when (obj) {
        is String -> println("String: ${obj.length} chars")
        is Int -> println("Integer: $obj")
        else -> println("Unknown type")
    }
}
```

### 📌 Loops

```kotlin
// ✅ Range (1 to 5)
for (i in 1..5) {
    print("$i ") // 1 2 3 4 5
}

// ✅ until (لا يشمل الرقم الأخير)
for (i in 1 until 5) {
    print("$i ") // 1 2 3 4
}

// ✅ downTo
for (i in 5 downTo 1) {
    print("$i ") // 5 4 3 2 1
}

// ✅ step
for (i in 1..10 step 2) {
    print("$i ") // 1 3 5 7 9
}
```

---

## 4️⃣ Classes & Objects - الكلاسات والكائنات

### 📌 Basic Class

```kotlin
class Person(val name: String, var age: Int) {
    var email: String = ""

    fun introduce() {
        println("Hi, I'm $name, $age years old")
    }
}

// الاستخدام
val person = Person("Ahmed", 25)
person.introduce()
```

### 📌 Data Classes ⭐

**للبيانات فقط - يُنشئ تلقائياً: toString(), equals(), hashCode(), copy()**

```kotlin
data class Product(
    val id: Int,
    val name: String,
    val price: Double
)

// الاستخدام
val phone = Product(1, "iPhone", 999.99)
val tablet = phone.copy(name = "iPad") // ✅ copy مع تعديل

println(phone) // Product(id=1, name=iPhone, price=999.99)
```

### 📌 Object Declaration (Singleton)

```kotlin
object DatabaseManager {
    fun connect() = println("Connected")
    fun disconnect() = println("Disconnected")
}

// الاستخدام
DatabaseManager.connect()
```

### 📌 Companion Object

**مثل static members في Java**

```kotlin
class MathUtil {
    companion object {
        const val PI = 3.14159
        fun square(x: Int) = x * x
    }
}

// الاستخدام
println(MathUtil.PI)       // 3.14159
println(MathUtil.square(5)) // 25
```

### 📌 Inheritance

```kotlin
// ✅ Base class - يجب أن تكون open
open class Animal(val name: String) {
    open fun makeSound() {
        println("Some sound")
    }
}

// ✅ Derived class
class Dog(name: String) : Animal(name) {
    override fun makeSound() {
        println("Woof!")
    }
}
```

### 📌 Visibility Modifiers

```kotlin
class BankAccount {
    private var balance = 0.0      // داخل Class فقط

    fun deposit(amount: Double) {
        if (amount > 0) balance += amount
    }

    fun getBalance() = balance     // ✅ طريقة آمنة
}
```

| Modifier    | الوصول                     |
| ----------- | -------------------------- |
| `public`    | في كل مكان (افتراضي)       |
| `private`   | داخل Class فقط             |
| `protected` | داخل Class والـ Subclasses |
| `internal`  | داخل Module نفسه           |

---

## 5️⃣ Collections - المجموعات

### 📌 List

```kotlin
// ✅ Immutable - لا يمكن التعديل
val colors = listOf("Red", "Green", "Blue")

// ✅ Mutable - يمكن التعديل
val fruits = mutableListOf("Apple", "Banana")
fruits.add("Orange")
fruits.remove("Banana")
```

### 📌 Set

**لا يسمح بالتكرار**

```kotlin
val numbers = setOf(1, 2, 3, 2, 1) // [1, 2, 3]

val cities = mutableSetOf("Cairo", "Alex")
cities.add("Giza")
```

### 📌 Map

```kotlin
// ✅ Immutable
val scores = mapOf(
    "Ahmed" to 95,
    "Sara" to 88
)
println(scores["Ahmed"]) // 95

// ✅ Mutable
val phoneBook = mutableMapOf("Ahmed" to "123456")
phoneBook["Ali"] = "789012"
phoneBook.remove("Ahmed")
```

### 📌 Collection Operations ⭐

**أدوات قوية للتعامل مع البيانات**

```kotlin
val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

// ✅ map - تحويل كل عنصر
val doubled = numbers.map { it * 2 }

// ✅ filter - تصفية
val evenNumbers = numbers.filter { it % 2 == 0 }

// ✅ find - إيجاد أول عنصر
val firstEven = numbers.find { it % 2 == 0 }

// ✅ any - هل يوجد؟
val hasLarge = numbers.any { it > 5 }

// ✅ all - هل الكل؟
val allPositive = numbers.all { it > 0 }

// ✅ reduce - دمج العناصر
val sum = numbers.reduce { acc, num -> acc + num }

// ✅ groupBy - تجميع
val grouped = numbers.groupBy {
    if (it % 2 == 0) "Even" else "Odd"
}
```

---

## 6️⃣ Advanced Concepts - المفاهيم المتقدمة

### 📌 Sealed Classes ⭐

**للتحكم في Hierarchy محدود - مثالي لـ State Management**

```kotlin
sealed class Result {
    data class Success(val data: String) : Result()
    data class Error(val message: String) : Result()
    object Loading : Result()
}

fun handleResult(result: Result) {
    when (result) {
        is Result.Success -> println("Data: ${result.data}")
        is Result.Error -> println("Error: ${result.message}")
        Result.Loading -> println("Loading...")
        // ✅ لا نحتاج else
    }
}
```

### 📌 Enum Classes

```kotlin
enum class Status(val code: Int) {
    PENDING(0),
    ACTIVE(1),
    COMPLETED(2);

    fun isFinished() = this == COMPLETED
}
```

### 📌 Interfaces

```kotlin
interface Clickable {
    fun click()                  // يجب تنفيذها

    fun doubleClick() {          // ✅ تنفيذ افتراضي
        println("Double clicked")
    }
}

class Button : Clickable {
    override fun click() {
        println("Button clicked")
    }
}
```

### 📌 Abstract Classes

```kotlin
abstract class Shape {
    abstract fun area(): Double

    fun describe() {             // ✅ Concrete method
        println("This is a shape")
    }
}

class Circle(val radius: Double) : Shape() {
    override fun area() = 3.14 * radius * radius
}
```

### 📌 Generics

```kotlin
class Box<T>(var item: T) {
    fun getItem(): T = item
}

// الاستخدام
val intBox = Box(123)
val stringBox = Box("Hello")
```

### 📌 Scope Functions ⭐

```kotlin
val person = Person("Ahmed", 25)

// ✅ let - للعمليات على nullable objects
person.name.let {
    println("Name is $it")
    it.length // القيمة المُرجعة
}

// ✅ apply - لتعديل properties
person.apply {
    age = 26
    email = "ahmed@example.com"
}

// ✅ also - للعمليات الجانبية
val list = mutableListOf<Int>().also {
    it.add(1)
    it.add(2)
}

// ✅ run - لتنفيذ block و return نتيجة
val result = person.run {
    introduce()
    "Done"
}

// ✅ with - للعمليات على object
with(person) {
    println("Name: $name")
    println("Age: $age")
}
```

| Function | Context Object | Return Value   | Use Case          |
| -------- | -------------- | -------------- | ----------------- |
| `let`    | `it`           | Lambda result  | Nullable objects  |
| `run`    | `this`         | Lambda result  | Computation       |
| `with`   | `this`         | Lambda result  | Object operations |
| `apply`  | `this`         | Context object | Object config     |
| `also`   | `it`           | Context object | Side effects      |

---

## 🎯 Best Practices - أفضل الممارسات

### 1️⃣ استخدم `val` بشكل افتراضي

```kotlin
// ✅ Good
val name = "Ahmed"

// ❌ Avoid
var name = "Ahmed" // إذا لم تحتاج للتعديل
```

### 2️⃣ استغل Null Safety

```kotlin
// ✅ Good
val length = userName?.length ?: 0

// ❌ Avoid
val length = userName!!.length
```

### 3️⃣ Data Classes للبيانات

```kotlin
// ✅ Good
data class User(val id: Int, val name: String)

// ❌ Avoid - كتابة يدوية
class User(val id: Int, val name: String) {
    override fun equals(other: Any?): Boolean { /* ... */ }
    override fun hashCode(): Int { /* ... */ }
}
```

### 4️⃣ استخدم Scope Functions بحكمة

```kotlin
// ✅ Good
person.apply {
    name = "Ahmed"
    age = 25
}

// ❌ Avoid
person.name = "Ahmed"
person.age = 25
```

### 5️⃣ Sealed Classes للـ States

```kotlin
// ✅ Good - Type-Safe
sealed class UiState {
    object Loading : UiState()
    data class Success(val data: List<Item>) : UiState()
    data class Error(val message: String) : UiState()
}

// ❌ Avoid - غير آمن
enum class State { LOADING, SUCCESS, ERROR }
```

### 6️⃣ Extension Functions للـ Utility

```kotlin
// ✅ Good
fun String.isValidEmail() = contains("@")
val valid = email.isValidEmail()

// ❌ Avoid
object StringUtil {
    fun isValidEmail(email: String) = email.contains("@")
}
val valid = StringUtil.isValidEmail(email)
```

### 7️⃣ Collections Operations

```kotlin
// ✅ Good - واضح وآمن
val adults = users.filter { it.age >= 18 }

// ❌ Avoid - معقد وعرضة للأخطاء
val adults = mutableListOf<User>()
for (user in users) {
    if (user.age >= 18) {
        adults.add(user)
    }
}
```

### 8️⃣ Named Arguments للوضوح

```kotlin
// ✅ Good
createUser(
    name = "Ahmed",
    age = 25,
    isActive = true
)

// ❌ Avoid - غير واضح
createUser("Ahmed", 25, true)
```

---

## 📱 في Android Development

### State Management

```kotlin
sealed class ProductState {
    object Loading : ProductState()
    data class Success(val products: List<Product>) : ProductState()
    data class Error(val message: String) : ProductState()
}
```

### Room Database

```kotlin
@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: Int,
    val name: String,
    val email: String
)
```

### API Response

```kotlin
data class ApiResponse<T>(
    val status: String,
    val data: T?,
    val message: String?
)
```

---

## 🎓 الخلاصة

### ✅ لماذا Kotlin؟

- **Null Safety** - يمنع معظم الأخطاء الشائعة
- **Concise Code** - كود أقل، إنتاجية أعلى
- **Interoperable** - متوافق 100% مع Java
- **Modern Features** - ميزات حديثة وقوية

### 📚 المفاهيم الأساسية

| المفهوم                 | الفائدة                   |
| ----------------------- | ------------------------- |
| **val/var**             | التحكم في الثبات والتغيير |
| **Null Safety**         | منع NullPointerException  |
| **Data Classes**        | تبسيط كود البيانات        |
| **Extension Functions** | مرونة هائلة               |
| **Sealed Classes**      | State Management آمن      |
| **Collections**         | معالجة البيانات بكفاءة    |

---

## 📖 مصادر إضافية

- [Kotlin Official Documentation](https://kotlinlang.org/docs/home.html)
- [Android Kotlin Fundamentals](https://developer.android.com/courses/kotlin-fundamentals/overview)
- [Kotlin Koans](https://play.kotlinlang.org/koans)
- [Kotlin by Example](https://play.kotlinlang.org/byExample/overview)

---
