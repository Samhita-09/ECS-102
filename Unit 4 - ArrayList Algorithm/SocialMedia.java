import java.util.ArrayList;

public class SocialMedia {
//     __________________________
//     - posts : ArrayList<String>
//     _______________________________________
//     + SocialMedia(filename : String) 1pts
//     + postsWithLength(minLength : int) : int 2pt
//     + postsWithHashtag(hashtag : String) : ArrayList<String> 2pt
//     + main(args : String[]) : void 5pts

    private  ArrayList<String> posts;

    public SocialMedia(String fileName) {
        posts = FileOperator.getStringData(fileName);
    }
    public int postsWithLength(int minLength) {
        int count = 0;
        
        return count;
    }
}