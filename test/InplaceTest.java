import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InplaceTest {
    Solution3 classUnderTest = new Solution3();

    @Test
    void rotate_01234_1(){
        int[] input = {0, 1, 2, 3, 4};
        int rotation = 1;

        int[] expected = {4, 0, 1, 2, 3};
        classUnderTest.rotate(input, rotation);

        assertArrayEquals(expected, input);
    }

    @Test
    void rotate_1234567_3(){
        int[] input = {1,2,3,4,5,6,7};
        int rotation = 3;

        int[] expected = {5,6,7,1,2,3,4};
        classUnderTest.rotate(input, rotation);

        assertArrayEquals(expected, input);
    }

    @Test
    void rotate_n1n100399_2(){
        int[] input = {-1,-100,3,99};
        int rotation = 2;

        int[] expected = {3,99,-1,-100};
        classUnderTest.rotate(input, rotation);

        assertArrayEquals(expected, input);
    }
}
