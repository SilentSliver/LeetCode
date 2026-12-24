package silversliver.silversliver_672;

import com.alibaba.fastjson.JSON;
import java.util.*;
import qubhjava.BaseSolution;


public class Solution extends BaseSolution {
    public int flipLights(int n, int presses) {
        
    }

    @Override
    public Object solve(String[] inputJsonValues) {
        int n = Integer.parseInt(inputJsonValues[0]);
		int presses = Integer.parseInt(inputJsonValues[1]);
        return JSON.toJSON(flipLights(n, presses));
    }
}
