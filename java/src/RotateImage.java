import shared.AssertUtils;
import shared.BaseTest;
import shared.MyReader;
import shared.TestReader;

public class RotateImage extends BaseTest {

    public static void main(String[] args) {
        RotateImage test = new RotateImage();
        test.runAllTests();
    }

    @Override
    protected void runTest(String testName, TestReader reader) {
        MyReader input = reader.readInput(testName);
        MyReader output = reader.readOutput(testName);

        int[][] matrix = input.next2DArray(int[][].class);
        int[][] expected = output.next2DArray(int[][].class);

        rotate(matrix);

        AssertUtils.assertEquals(matrix, expected);
    }

    public void rotate(int[][] matrix) {

    }
}
