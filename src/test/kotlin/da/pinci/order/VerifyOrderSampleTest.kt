package da.pinci.order

import da.pinci.da.pinci.order.DependencyModel
import da.pinci.da.pinci.order.VerifyOrderSample
import io.mockk.mockk
import io.mockk.verifyOrder
import io.mockk.verifySequence
import org.junit.jupiter.api.Test

class VerifyOrderSampleTest {

    val dependencyModel = mockk<DependencyModel>(relaxed = true)

    @Test
    fun `The processing call order is correct`() {
        val sut = VerifyOrderSample(dependencyModel)
        sut.process()
        verifyOrder {
            dependencyModel.first()
            dependencyModel.third()
        }
    }

    @Test
    fun `The processing call sequence is correct`() {
        val sut = VerifyOrderSample(dependencyModel)
        sut.process()
        verifySequence {
            dependencyModel.first()
            dependencyModel.second()
            dependencyModel.third()
        }
    }
}