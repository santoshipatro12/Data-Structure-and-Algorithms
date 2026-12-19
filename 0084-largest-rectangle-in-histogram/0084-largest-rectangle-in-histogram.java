class Solution {
    public int largestRectangleArea(int[] heights) {
        
        int n = heights.length;
        int maxArea =0;

        Stack <Integer> stack = new Stack <>();

        for(int i=0; i<=n ; i++){

            int curr =(i==n) ? 0: heights[i];

            while(!stack.isEmpty() && curr < heights[stack.peek()]){
                int h = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i- stack.peek()-1;

                int area = width* h;

                maxArea = Math.max(area, maxArea);
            }
            if(i < n){
                stack.push(i);
            }
        }
        return maxArea;
        
    }
}