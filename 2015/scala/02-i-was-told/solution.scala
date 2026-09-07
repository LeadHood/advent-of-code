import scala.io.Source

def parseLine(line: String): Array[Int] = {
    val numbersString: Array[String] = line.split('x')
    val numbers: Array[Int] = for s <- numbersString yield s.toInt
    return numbers
}

def calculateLineA(numbers: Array[Int]): Int = {
    val numbersMultiplied: Array[Int] = Array(numbers(0) * numbers(1), numbers(1) * numbers(2), numbers(0) * numbers(2))

    var lowest: Int = Int.MaxValue 
    for num <- numbersMultiplied do {
        if num < lowest then lowest = num
    }

    var sum = 2 * (numbersMultiplied(0) + numbersMultiplied(1) + numbersMultiplied(2)) + lowest

    return sum
}

def solA(lines: List[String]): Int = {
    var sum: Int = 0
    for line <- lines do {
        val nums: Array[Int] = parseLine(line)
        sum += calculateLineA(nums)
    }

    return sum
}

def calculateLineB(numbers: Array[Int]): Int = {
    var highest: Int = -1
    var sum: Int = 0

    for num <- numbers do {
        sum += 2 * num
        if num > highest then highest = num
    }

    sum -= 2 * highest
    sum += numbers(0) * numbers(1) * numbers(2)
    return sum
}

def solB(lines: List[String]): Int = {
    var sum: Int = 0

    for line <- lines do {
        val nums: Array[Int] = parseLine(line)
        sum += calculateLineB(nums)
    }

    return sum
}

@main def entry(): Unit = {
    var filename = "input.txt"
    // var filename = "test1.txt"

    val lines: List[String] = Source.fromFile(filename).getLines().toList

    println("Solution A: " + solA(lines))
    println("Solution B: " + solB(lines))
}