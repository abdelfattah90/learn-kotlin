/*
═══════════════════════════════════════════════════════════════════
                    🎓 KOTLIN COMPLETE GUIDE 🎓
                    For Android Development
═══════════════════════════════════════════════════════════════════

📚 **Language Guide - الفهرس**

1️⃣ المفاهيم الأساسية (Basic Concepts)
2️⃣ Functions (الدوال)
3️⃣ Control Flow (التحكم في التدفق)
4️⃣ Classes & Objects (الكلاسات والكائنات)
5️⃣ Collections (المجموعات)
6️⃣ Advanced Concepts (المفاهيم المتقدمة)

═══════════════════════════════════════════════════════════════════
*/


/*
═══════════════════════════════════════════════════════════════════
1️⃣ المفاهيم الأساسية (Basic Concepts)
═══════════════════════════════════════════════════════════════════

📌 **val vs var**
- val: للقيم الثابتة (Immutable) - مثل final في Java
- var: للقيم المتغيرة (Mutable)

💡 Best Practice: استخدم val دائماً إلا إذا كنت تحتاج لتغيير القيمة
*/

fun basicConcepts() {
    // ✅ val - لا يمكن تغيير القيمة
    val name = "Ahmed" 
    // name = "Ali" ❌ خطأ - لا يمكن تعديل val
    
    // ✅ var - يمكن تغيير القيمة
    var age = 25
    age = 26 // ✅ صحيح
    
    /*
    📌 **أنواع البيانات (Data Types)**
    - Kotlin يستنتج النوع تلقائياً (Type Inference)
    - لكن يمكنك تحديد النوع بشكل صريح
    */
    
    val number: Int = 10           // Integer
    val price: Double = 99.99      // Double
    val letter: Char = 'A'         // Character
    val isActive: Boolean = true   // Boolean
    val text: String = "Hello"     // String
    
    /*
    📌 **Null Safety**
    - من أقوى ميزات Kotlin
    - يمنع NullPointerException
    */
    
    // ❌ لا يقبل null بشكل افتراضي
    // var userName: String = null // خطأ
    
    // ✅ إضافة ? للسماح بـ null
    var userName: String? = null
    userName = "Ali"
    
    // ⚠️ استخدام Safe Call (?.) لتجنب الأخطاء
    val length = userName?.length // إذا كان null يرجع null
    
    // ⚠️ استخدام !! للتأكيد (استخدمه بحذر)
    // val len = userName!!.length // إذا كان null سيحدث Exception
    
    // ✅ Elvis Operator (?:) - قيمة بديلة
    val finalLength = userName?.length ?: 0 // إذا null يرجع 0
    
    /*
    📌 **String Templates**
    - لدمج المتغيرات داخل النص بسهولة
    */
    
    val fullName = "Ahmed Ali"
    val userAge = 25
    
    // ✅ استخدام $ للمتغيرات البسيطة
    println("Name: $fullName")
    
    // ✅ استخدام ${} للتعبيرات المعقدة
    println("Next year age: ${userAge + 1}")
    println("Name length: ${fullName.length}")
}


/*
═══════════════════════════════════════════════════════════════════
2️⃣ Functions (الدوال)
═══════════════════════════════════════════════════════════════════

📌 **Function Declaration**
- fun للتعريف عن الدالة
- تحديد النوع المُرجع بعد ()
*/

// ✅ دالة بسيطة
fun greet(name: String): String {
    return "Hello, $name"
}

// ✅ Single-Expression Function - للدوال البسيطة
fun add(a: Int, b: Int) = a + b

/*
📌 **Default Parameters**
- قيم افتراضية للمعاملات
- مفيد جداً في تقليل عدد الدوال المكررة
*/

fun createUser(name: String, age: Int = 18, isActive: Boolean = true) {
    println("User: $name, Age: $age, Active: $isActive")
}

/*
📌 **Named Arguments**
- تسمية المعاملات عند الاستدعاء
- يجعل الكود أكثر وضوحاً
*/

fun demonstrateNamedArgs() {
    // ✅ استدعاء عادي
    createUser("Ali", 25, false)
    
    // ✅ استخدام القيم الافتراضية
    createUser("Sara")
    
    // ✅ Named Arguments - أوضح وأفضل
    createUser(name = "Ahmed", isActive = false)
}

/*
📌 **Extension Functions**
- إضافة دوال لأي Class دون تعديله
- قوية جداً ومفيدة في Android
*/

// ✅ إضافة دالة لـ String
fun String.addExclamation() = "$this!"

fun testExtension() {
    val msg = "Hello".addExclamation() // "Hello!"
    println(msg)
}

/*
📌 **Infix Functions**
- لجعل الكود أكثر قراءة وطبيعية
- يجب أن تأخذ معامل واحد فقط
*/

infix fun Int.times(str: String) = str.repeat(this)

fun testInfix() {
    val result = 3 times "Ha" // "HaHaHa"
    println(result)
}

/*
📌 **Higher-Order Functions & Lambda**
- دوال تستقبل دوال أخرى كمعاملات
- Lambda: دالة بدون اسم
*/

// ✅ Higher-Order Function
fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}

fun testLambda() {
    // ✅ Lambda Expression
    val sum = calculate(5, 3) { x, y -> x + y }
    val multiply = calculate(5, 3) { x, y -> x * y }
    
    println("Sum: $sum, Multiply: $multiply")
    
    // ✅ استخدام Lambda مع Collections
    val numbers = listOf(1, 2, 3, 4, 5)
    val doubled = numbers.map { it * 2 } // [2, 4, 6, 8, 10]
    println("Doubled: $doubled")
}


/*
═══════════════════════════════════════════════════════════════════
3️⃣ Control Flow (التحكم في التدفق)
═══════════════════════════════════════════════════════════════════

📌 **if Expression**
- if في Kotlin هو Expression (يرجع قيمة)
- ليس فقط Statement
*/

fun checkAge(age: Int): String {
    // ✅ if كـ Expression
    val result = if (age >= 18) "Adult" else "Minor"
    return result
}

/*
📌 **when Expression**
- بديل أقوى وأوضح لـ switch في Java
- يدعم أنواع متعددة وشروط مرنة
*/

fun describeNumber(x: Int): String {
    return when (x) {
        0 -> "Zero"
        1, 2, 3 -> "Small number"
        in 4..10 -> "Medium number"
        else -> "Large number"
    }
}

fun checkType(obj: Any) {
    when (obj) {
        is String -> println("String of length ${obj.length}")
        is Int -> println("Integer: $obj")
        else -> println("Unknown type")
    }
}

/*
📌 **Loops**
- for, while, do-while
- Ranges للتكرار بطريقة أنيقة
*/

fun demonstrateLoops() {
    // ✅ for loop مع range
    for (i in 1..5) { // 1 to 5
        print("$i ")
    }
    println()
    
    // ✅ for مع until (لا يشمل الرقم الأخير)
    for (i in 1 until 5) { // 1 to 4
        print("$i ")
    }
    println()
    
    // ✅ for مع downTo
    for (i in 5 downTo 1) { // 5 to 1
        print("$i ")
    }
    println()
    
    // ✅ for مع step
    for (i in 1..10 step 2) { // 1, 3, 5, 7, 9
        print("$i ")
    }
    println()
    
    // ✅ while loop
    var count = 0
    while (count < 3) {
        println("Count: $count")
        count++
    }
}


/*
═══════════════════════════════════════════════════════════════════
4️⃣ Classes & Objects (الكلاسات والكائنات)
═══════════════════════════════════════════════════════════════════

📌 **Class Declaration**
- بناء بسيط ومختصر
- Properties يمكن تعريفها في Primary Constructor
*/

// ✅ Class بسيط
class Person(val name: String, var age: Int) {
    // Property إضافية
    var email: String = ""
    
    // Method
    fun introduce() {
        println("Hi, I'm $name, $age years old")
    }
}

/*
📌 **Constructors**
- Primary Constructor: في تعريف الـ Class
- Secondary Constructor: داخل الـ Class body
*/

class User(val username: String) {
    var email: String = ""
    
    // ✅ Secondary Constructor
    constructor(username: String, email: String) : this(username) {
        this.email = email
    }
    
    // ✅ init block - يُنفذ عند إنشاء الكائن
    init {
        println("User created: $username")
    }
}

/*
📌 **Data Classes**
- للبيانات فقط
- يُنشئ تلقائياً: toString(), equals(), hashCode(), copy()
- مهم جداً في Android (Room, API responses)
*/

data class Product(
    val id: Int,
    val name: String,
    val price: Double
)

fun testDataClass() {
    val product1 = Product(1, "Phone", 999.99)
    val product2 = product1.copy(name = "Tablet") // ✅ copy مع تعديل
    
    println(product1) // يطبع بشكل جميل
    println(product1 == product2) // false
}

/*
📌 **Object Declaration (Singleton)**
- لإنشاء Singleton بكل بساطة
- مفيد للـ Utilities و Managers
*/

object DatabaseManager {
    fun connect() = println("Database connected")
    fun disconnect() = println("Database disconnected")
}

/*
📌 **Companion Object**
- مثل static members في Java
- يُستخدم داخل Class
*/

class MathUtil {
    companion object {
        const val PI = 3.14159
        fun square(x: Int) = x * x
    }
}

fun testCompanion() {
    println(MathUtil.PI)
    println(MathUtil.square(5))
}

/*
📌 **Inheritance**
- open: للسماح بالوراثة
- override: لإعادة تعريف الدوال
*/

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

/*
📌 **Visibility Modifiers**
- public: الافتراضي - مرئي في كل مكان
- private: داخل الـ Class فقط
- protected: داخل الـ Class والـ Subclasses
- internal: داخل الـ Module نفسه
*/

class BankAccount {
    private var balance = 0.0 // ❌ لا يمكن الوصول من خارج Class
    
    fun deposit(amount: Double) {
        if (amount > 0) balance += amount
    }
    
    fun getBalance() = balance // ✅ طريقة آمنة للوصول
}


/*
═══════════════════════════════════════════════════════════════════
5️⃣ Collections (المجموعات)
═══════════════════════════════════════════════════════════════════

📌 **List**
- Immutable: listOf
- Mutable: mutableListOf
*/

fun demonstrateLists() {
    // ✅ Immutable List - لا يمكن التعديل
    val colors = listOf("Red", "Green", "Blue")
    // colors.add("Yellow") ❌ خطأ
    
    // ✅ Mutable List - يمكن التعديل
    val fruits = mutableListOf("Apple", "Banana")
    fruits.add("Orange") // ✅ صحيح
    fruits.remove("Banana")
    
    println(fruits)
}

/*
📌 **Set**
- لا يسمح بالتكرار
- Immutable: setOf
- Mutable: mutableSetOf
*/

fun demonstrateSets() {
    val numbers = setOf(1, 2, 3, 2, 1) // [1, 2, 3]
    println(numbers) // التكرار تم حذفه
    
    val cities = mutableSetOf("Cairo", "Alex")
    cities.add("Giza")
    println(cities)
}

/*
📌 **Map**
- Key-Value pairs
- Immutable: mapOf
- Mutable: mutableMapOf
*/

fun demonstrateMaps() {
    // ✅ Immutable Map
    val scores = mapOf(
        "Ahmed" to 95,
        "Sara" to 88,
        "Ali" to 92
    )
    
    println(scores["Ahmed"]) // 95
    
    // ✅ Mutable Map
    val phoneBook = mutableMapOf(
        "Ahmed" to "123456",
        "Sara" to "789012"
    )
    
    phoneBook["Ali"] = "345678" // إضافة
    phoneBook.remove("Sara") // حذف
    
    println(phoneBook)
}

/*
📌 **Collection Operations**
- أدوات قوية جداً للتعامل مع البيانات
- مستخدمة بكثرة في Android (LiveData, Flow)
*/

fun demonstrateOperations() {
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    
    // ✅ map - تحويل كل عنصر
    val doubled = numbers.map { it * 2 }
    println("Doubled: $doubled")
    
    // ✅ filter - تصفية العناصر
    val evenNumbers = numbers.filter { it % 2 == 0 }
    println("Even: $evenNumbers")
    
    // ✅ find - إيجاد أول عنصر
    val firstEven = numbers.find { it % 2 == 0 }
    println("First even: $firstEven")
    
    // ✅ any - هل يوجد عنصر يحقق الشرط؟
    val hasLarge = numbers.any { it > 5 }
    println("Has large: $hasLarge")
    
    // ✅ all - هل كل العناصر تحقق الشرط؟
    val allPositive = numbers.all { it > 0 }
    println("All positive: $allPositive")
    
    // ✅ reduce - دمج العناصر
    val sum = numbers.reduce { acc, num -> acc + num }
    println("Sum: $sum")
    
    // ✅ groupBy - تجميع حسب شرط
    val grouped = numbers.groupBy { if (it % 2 == 0) "Even" else "Odd" }
    println("Grouped: $grouped")
}


/*
═══════════════════════════════════════════════════════════════════
6️⃣ Advanced Concepts (المفاهيم المتقدمة)
═══════════════════════════════════════════════════════════════════

📌 **Sealed Classes**
- للتحكم في Hierarchy محدود
- مثالي لـ State Management في Android
- بديل أفضل لـ Enums المعقدة
*/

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
        // ✅ لا نحتاج else - المترجم يعرف كل الحالات
    }
}

/*
📌 **Enum Classes**
- للقيم الثابتة والمحددة
- يمكن إضافة Properties و Methods
*/

enum class Status(val code: Int) {
    PENDING(0),
    ACTIVE(1),
    COMPLETED(2);
    
    fun isFinished() = this == COMPLETED
}

/*
📌 **Interfaces**
- تعريف Contract
- يمكن أن تحتوي على تنفيذ افتراضي
*/

interface Clickable {
    fun click() // يجب تنفيذها
    fun doubleClick() { // ✅ تنفيذ افتراضي
        println("Double clicked")
    }
}

class Button : Clickable {
    override fun click() {
        println("Button clicked")
    }
}

/*
📌 **Abstract Classes**
- لا يمكن إنشاء Instance منها مباشرة
- تحتوي على دوال Abstract و Concrete
*/

abstract class Shape {
    abstract fun area(): Double
    
    fun describe() { // ✅ Concrete method
        println("This is a shape")
    }
}

class Circle(val radius: Double) : Shape() {
    override fun area() = 3.14 * radius * radius
}

/*
📌 **Generics**
- للكتابة Type-Safe و Reusable
*/

class Box<T>(var item: T) {
    fun getItem(): T = item
}

fun testGenerics() {
    val intBox = Box(123)
    val stringBox = Box("Hello")
    
    println(intBox.getItem())
    println(stringBox.getItem())
}

/*
📌 **Delegation**
- تفويض المسؤولية لكائن آخر
- by keyword
*/

interface Printer {
    fun print()
}

class ConsolePrinter : Printer {
    override fun print() = println("Printing to console")
}

// ✅ Delegation - تفويض print إلى printer
class Document(printer: Printer) : Printer by printer

/*
📌 **Scope Functions**
- let, run, with, apply, also
- لتبسيط الكود وجعله أكثر قراءة
*/

fun demonstrateScopeFunctions() {
    val person = Person("Ahmed", 25)
    
    // ✅ let - للعمليات على nullable objects
    val length = person.name.let { 
        println("Name is $it")
        it.length // آخر سطر هو القيمة المُرجعة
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
        println("List created")
    }
    
    // ✅ run - لتنفيذ block و return نتيجة
    val result = person.run {
        introduce()
        "Done" // القيمة المُرجعة
    }
    
    // ✅ with - للعمليات على object بدون return
    with(person) {
        println("Name: $name")
        println("Age: $age")
    }
}


/*
═══════════════════════════════════════════════════════════════════
                    📝 الخلاصة وماذا تعلمنا؟
═══════════════════════════════════════════════════════════════════

✅ **Kotlin هي لغة حديثة وقوية:**
- Null Safety يمنع معظم الأخطاء الشائعة
- Concise Code - كود أقل، إنتاجية أعلى
- Interoperable مع Java بشكل كامل

✅ **المفاهيم الأساسية:**
- val/var للتحكم في الثبات والتغيير
- Null Safety (?, !!, ?:) أساسي في Kotlin
- Data Classes مثالية للبيانات
- Extension Functions تضيف مرونة هائلة

✅ **في Android Development:**
- Sealed Classes للـ State Management
- Coroutines (لم نغطيها هنا) للـ Async Operations
- Collections Operations مع LiveData/Flow
- Data Classes مع Room Database

═══════════════════════════════════════════════════════════════════
                    🎯 Best Practices
═══════════════════════════════════════════════════════════════════

1️⃣ **استخدم val بشكل افتراضي**
   - var فقط عند الضرورة
   - يجعل الكود أكثر أماناً

2️⃣ **استغل Null Safety**
   - لا تستخدم !! إلا عند التأكد 100%
   - استخدم ?. و ?: دائماً

3️⃣ **Data Classes للبيانات**
   - لا تكتب equals/hashCode/toString يدوياً
   - استخدم copy() للتعديل

4️⃣ **استخدم Scope Functions بحكمة**
   - let: للـ nullable objects
   - apply: لتهيئة Objects
   - run: للـ computation

5️⃣ **Sealed Classes للـ States**
   - بدلاً من Enums المعقدة
   - Type-Safe State Management

6️⃣ **Extension Functions للـ Utility**
   - بدلاً من Helper Classes
   - أكثر طبيعية وقراءة

7️⃣ **Collections Operations**
   - map, filter, reduce بدلاً من Loops
   - أكثر وضوحاً وأقل أخطاء

8️⃣ **Named Arguments للوضوح**
   - خاصة مع multiple parameters
   - يجعل الكود Self-Documenting

═══════════════════════════════════════════════════════════════════
*/


// 🎯 Main Function - لتشغيل جميع الأمثلة
fun main() {
    println("═══════════════════════════════════════════")
    println("        🎓 KOTLIN GUIDE EXAMPLES 🎓")
    println("═══════════════════════════════════════════\n")
    
    basicConcepts()
    println("\n" + "─".repeat(50) + "\n")
    
    testLambda()
    println("\n" + "─".repeat(50) + "\n")
    
    demonstrateLoops()
    println("\n" + "─".repeat(50) + "\n")
    
    demonstrateOperations()
    println("\n" + "─".repeat(50) + "\n")
    
    demonstrateScopeFunctions()
    
    println("\n═══════════════════════════════════════════")
    println("        ✅ Examples Completed!")
    println("═══════════════════════════════════════════")
}