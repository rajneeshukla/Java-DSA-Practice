package HASHMAP;

public class floodfill 
{
    public void helper(int [][] image, int sr, int sc, int color, boolean vis[][], int orgCol)
    {
        if(sr < 0 || sc < 0|| sr>= image.length || sc>=image[0].length||vis[sr][sc]|| image[sr][sc] != orgCol)
        {
            return ;
        }
        image[sr][sc] = color;
       //left
       helper(image ,sr, sc-1, color ,vis, orgCol);
       helper(image ,sr, sc+1, color ,vis, orgCol);//right
       helper(image ,sr-1, sc, color ,vis, orgCol);//up
       helper(image ,sr+1, sc, color ,vis, orgCol);//down
    }
    public int[][] floodFill(int [][] image, int sr, int sc, int color)
    {
        boolean vis[][] = new boolean[image.length][image[0].length];// dont write both same because one is row and other is col;
        helper(image,sr, sc ,color, vis, image[sr][sc]);
        return image;
    }
   public static void main (String args[])
   {
       // and implement by yourself;
   }   
}
