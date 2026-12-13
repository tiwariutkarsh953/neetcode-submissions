class Solution {
    public int maxArea(int[] heights) {
        int l=0;
        int r=heights.length-1;
        int maxArea=0;
        while(l<r)
        {
            int width=r-l;
            int minLength=Math.min(heights[l],heights[r]);
            int area=minLength*width;
            if(heights[l]<heights[r])
            {
                l++;
            }
            else{
                r--;
            }
            if(maxArea<area)
            {
                maxArea=area;
            }

        }
        return maxArea;
        
    }
}
