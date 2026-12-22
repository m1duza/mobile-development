/*
Реализуйте функцию configurePerson(block: Person.() -> Unit): Person, которая создаёт Person,
 применяет к нему block и возвращает его.
 */

class Person {
    var name: String = ""
    var age: Int = 0
    override fun toString() = "Person(name=$name, age=$age)"
}

// Ваша реализация:
fun configurePerson(block: Person.() -> Unit): Person {

    val p = Person()
    p.block()
    return(p)
}

fun main() {
    val p = configurePerson {
       name = "Ivan"
        age = 25
    }
    println(p) // Person(name=Ivan, age=25)
}