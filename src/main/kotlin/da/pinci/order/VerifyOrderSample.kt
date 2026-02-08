package da.pinci.da.pinci.order

class VerifyOrderSample(
    private val dependencyModel: DependencyModel
) {
    fun process() {
        dependencyModel.first()
        dependencyModel.second()
        dependencyModel.third()
    }
}

class DependencyModel() {
    fun first() {
        println("First")
    }

    fun second() {
        println("Second")
    }

    fun third() {
        println("Third")
    }
}