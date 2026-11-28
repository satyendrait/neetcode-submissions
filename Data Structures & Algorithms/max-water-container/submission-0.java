class Solution {
    public int maxArea(int[] heights) {
        int area = 0;
        for (int i = 0; i < heights.length; i++) {
            for (int j = i + 1; j < heights.length; j++) {
                int l = j - i;
                int h = Math.min(heights[i], heights[j]);
                int ta = l * h;
                area = Math.max(area, ta);
            }
        }
        return area;
    }
}
