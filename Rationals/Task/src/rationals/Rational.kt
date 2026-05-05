package rationals

import java.math.BigInteger

class Rational(n: BigInteger, d: BigInteger) : Comparable<Rational> {
    val numerator: BigInteger
    val denominator: BigInteger

    init {
        require(d != BigInteger.ZERO) { "Denominator cannot be zero" }
        // Спрощуємо дріб відразу при створенні (Greatest Common Divisor)
        val gcd = n.gcd(d)
        val sign = d.signum().toBigInteger()
        numerator = (n / gcd) * sign
        denominator = (d / gcd) * sign
    }

    // Оператори
    operator fun plus(other: Rational) =
        Rational(numerator * other.denominator + other.numerator * denominator, denominator * other.denominator)

    operator fun minus(other: Rational) =
        Rational(numerator * other.denominator - other.numerator * denominator, denominator * other.denominator)

    operator fun times(other: Rational) =
        Rational(numerator * other.numerator, denominator * other.denominator)

    operator fun div(other: Rational) =
        Rational(numerator * other.denominator, denominator * other.numerator)

    operator fun unaryMinus() = Rational(-numerator, denominator)

    override fun compareTo(other: Rational): Int =
        (numerator * other.denominator).compareTo(other.numerator * denominator)

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Rational) return false
        return numerator == other.numerator && denominator == other.denominator
    }

    override fun hashCode(): Int = 31 * numerator.hashCode() + denominator.hashCode()

    override fun toString(): String {
        return if (denominator == BigInteger.ONE) "$numerator" else "$numerator/$denominator"
    }
}

// Методи розширення для створення раціональних чисел
infix fun Int.divBy(other: Int) = Rational(this.toBigInteger(), other.toBigInteger())
infix fun Long.divBy(other: Long) = Rational(this.toBigInteger(), other.toBigInteger())
infix fun BigInteger.divBy(other: BigInteger) = Rational(this, other)

fun String.toRational(): Rational {
    val parts = split("/")
    return if (parts.size == 1) {
        Rational(parts[0].toBigInteger(), BigInteger.ONE)
    } else {
        Rational(parts[0].toBigInteger(), parts[1].toBigInteger())
    }
}