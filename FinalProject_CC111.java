import java.util.Scanner;
public class FinalProject_CC111{
    public static void main(String[] args) throws InterruptedException{
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Final Project:");
            System.out.println("-----------------------------------------------------------");
            System.out.println("Select a Song:");
            System.out.println("1101 - Lifetime - by Ben&Ben");
            System.out.println("0919 - All Too Well - by Taylor Swift");
            System.out.println("0226 - Iris - by The Goo Goo Dolls");
            System.out.println("1213 - Autumn - by Ben&Ben and Belle Mariano");
            System.out.println("0101 - All I Want For Christmas Is You - by Mariah Carey");
            System.out.println("-----------------------------------------------------------");
            System.out.print("Enter the number: ");

            String input = sc.nextLine().toLowerCase();

            if (input.equals("exit")) {
                break;
            }

            else if (input.equals("1101")) {

                System.out.println("\nLifetime - by Ben&Ben\n");

                String[] lifetimeLyrics = {
                    "Was there a lifetime waiting for us in a world where I was yours?",
                    "Paper planes and porcelain",
                    "Smell of rain through the window pane",
                    "And the sight of you",
                    "Oh, you were a good dream\n",
                    "I was scared to lose you then",
                    "But secrets turn into regrets",
                    "Buried feelings grow",
                    "Oh, you were a good dream\n",
                    "Was there a lifetime waiting for us in a world where I was yours?",
                    "Was it the wrong time, what if we tried giving in a little more",
                    "To the warmth we had before?\n",
                    "Tangled with another's eyes",
                    "Never mind, you were never mine",
                    "Glimpse of me and you",
                    "Oh, you were a good dream\n",
                    "Was there a lifetime waiting for us in a world where I was yours?",
                    "Was it the wrong time, what if we tried giving in a little more?\n",
                    "I'd spend a lifetime waiting in vain just to go back to the way we were before",
                    "Was it the wrong time, what if we tried giving in a little more",
                    "To the warmth we had before?\n",
                    "Is there a lifetime waiting for us?",
                    "All this time, I have been yours\n",
                  };

                printLyrics(lifetimeLyrics);                     
                
            }

            else if (input.equals("0919")) {

                System.out.println("\nAll Too Well - by Taylor Swift\n");

                String[] allTooWellLyrics = {
                    "I walked through the door with you, the air was cold",
                    "But something 'bout it felt like home somehow",
                    "And I left my scarf there at your sister's house",
                    "And you've still got it in your drawer even now\n",
                    "Oh, your sweet disposition and my wide-eyed gaze",
                    "We're singing in the car, getting lost Upstate",
                    "Autumn leaves falling down like pieces into place",
                    "And I can picture it after all these days\n",
                    "And I know it's long gone",
                    "And that magic's not here no more",
                    "And I might be okay",
                    "But I'm not fine at all\n",
                    "'Cause there we are again on that little town street",
                    "You almost ran the red 'cause you were looking over at me",
                    "Wind in my hair, I was there, I remember it all too well\n",
                    "Photo album on the counter, your cheeks were turning red",
                    "You used to be a little kid with glasses in a twin-sized bed",
                    "And your mother's telling stories 'bout you on a tee-ball team",
                    "You tell me 'bout your past, thinking your future was me\n",
                    "And I know it's long gone",
                    "And there was nothing else I could do",
                    "And I forget about you long enough",
                    "To forget why I needed to\n",
                    "'Cause there we are again in the middle of the night",
                    "We're dancing 'round the kitchen in the refrigerator light",
                    "Down the stairs, I was there, I remember it all too well, yeah\n",
                    "Maybe we got lost in translation, maybe I asked for too much",
                    "But maybe this thing was a masterpiece 'til you tore it all up",
                    "Running scared, I was there, I remember it all too well\n",
                    "And you call me up again just to break me like a promise",
                    "So casually cruel in the name of being honest",
                    "I'm a crumpled up piece of paper lying here",
                    "'Cause I remember it all, all, all... too well\n",
                    "Time won't fly, it's like I'm paralyzed by it",
                    "I'd like to be my old self again, but I'm still trying to find it",
                    "After plaid shirt days and nights when you made me your own",
                    "Now you mail back my things and I walk home alone\n",
                    "But you keep my old scarf from that very first week",
                    "'Cause it reminds you of innocence and it smells like me",
                    "You can't get rid of it 'cause you remember it all too well, yeah\n",
                    "'Cause there we are again, when I loved you so",
                    "Back before you lost the one real thing you've ever known",
                    "It was rare, I was there, I remember it all too well\n",
                    "Wind in my hair, you were there, you remember it all",
                    "Down the stairs, you were there, you remember it all",
                    "It was rare, I was there, I remember it all too well\n",
                 };

                printLyrics(allTooWellLyrics);         
                             
            }

            else if (input.equals("0226")) {

                System.out.println("\nIris - by The Goo Goo Dolls\n");

                String[] irisLyrics = {
                    "And I'd give up forever to touch you",
                    "'Cause I know that you feel me somehow",
                    "You're the closest to Heaven that I'll ever be",
                    "And I don't wanna go home right now\n",
                    "And all I can taste is this moment",
                    "And all I can breathe is your life",
                    "And sooner or later, it's over",
                    "I just don't wanna miss you tonight\n",
                    "And I don't want the world to see me",
                    "'Cause I don't think that they'd understand",
                    "When everything's meant to be broken",
                    "I just want you to know who I am\n",
                    "Well, you can't fight the tears that ain't comin'",
                    "Or the moment of truth in your lies",
                    "When everything feels like the movies",
                    "Yeah, you bleed just to know you're alive\n",
                    "And I don't want the world to see me",
                    "'Cause I don't think that they'd understand",
                    "When everything's meant to be broken",
                    "I just want you to know who I am\n",
                    "And I don't want the world to see me",
                    "'Cause I don't think that they'd understand",
                    "When everything's meant to be broken",
                    "I just want you to know who I am\n",
                    "And I don't want the world to see me",
                    "'Cause I don't think that they'd understand",
                    "When everything's meant to be broken",
                    "I just want you to know who I am\n",
                    "I just want you to know who I am",
                    "I just want you to know (who I am)",
                    "I just want you to know",
                    "I just want you to know who I am\n",
                 };

                printLyrics(irisLyrics);
                              
            }
            
            else if (input.equals("1213")) {

                System.out.println("\nAutumn - by Ben&Ben and Belle Mariano\n");

                String[] autumnLyrics = {
                    "Autumn nights, I confine",
                    "Myself in galleries of us, just because I miss you",
                    "You don't have to remind, me of the pains of circumstance",
                    "That demand our distance\n",
                    "And I'll be right here, in case you need to talk",
                    "I'm just a call away from you\n",
                    "Why can't we be together, baby?",
                    "Why does it take so long?",
                    "Why can't we be together, baby?",
                    "Should we keep holding on",
                    "Even when hope seems gone?\n",
                    "Autumn leaves fall on me",
                    "They rustle as I walk alone",
                    "I wish I was with you",
                    "I'd take a chance, hold your hand",
                    "You'd say no, 'cause you've always been",
                    "Just a bit low-key\n",
                    "Oh, pardon me for daydreaming",
                    "It's all that I have left for now\n",
                    "Why can't we be together, baby?",
                    "Why does it take so long? (take so long)",
                    "Why can't we be together, baby?",
                    "Should we keep holding on",
                    "Even when hope seems gone?\n",
                    "Must we always be in different seasons?",
                    "I don't wanna lose this",
                    "I hunger for your kiss",
                    "Can I get a piece of your affection?\n",
                    "In all of the madness, baby",
                    "I just wanna be with you",
                    "I just wanna be with you\n",
                    "Autumn nights",
                    "Why does it take so long?",
                    "Autumn night",
                    "Should we keep holding on?\n",
                    "Why can't we be together, baby?",
                    "Why does it take so long?",
                    "Why can't we be together, baby?",
                    "Should we keep holding on",
                    "Even when hope seems gone?\n",
                    "Guess we'll keep hoping on, on, on\n",
                  }; 
                    
                 printLyrics(autumnLyrics);
                       
            }

            else if (input.equals("0101")) {

                System.out.println("\nAll I Want For Christmas Is You - by Mariah Carey\n");

                String[] christmasSongLyrics = {
                    "Yeah\n",
                    "I just can't wait, yeah\n",
                    "I don't want a lot for Christmas",
                    "There is just one thing I need (and I)",
                    "Don't care about the presents",
                    "Underneath the Christmas tree\n",
                    "I don't need to hang my stocking",
                    "There upon the fireplace",
                    "Santa Claus won't make me happy",
                    "With a toy on Christmas day\n",
                    "I just want you for my own",
                    "More than you could ever know",
                    "Make my wish come true",
                    "All I want for Christmas is you",
                    "You, baby\n",
                    "Oh, I won't ask for much this Christmas",
                    "I won't even wish for snow (and I)",
                    "I'm just gonna keep on waiting",
                    "Underneath the mistletoe\n",
                    "I won't make a list and send it",
                    "To the North Pole for Saint Nick",
                    "I won't even stay awake to",
                    "Hear those magic reindeer click\n",
                    "'Cause I just want you here tonight",
                    "Holding on to me so tight",
                    "What more can I do?",
                    "'Cause baby, all I want for Christmas is you",
                    "You, baby\n",
                    "Oh-oh",
                    "All the lights are shining so brightly everywhere",
                    "And the sound of children",
                    "Laughter fills the air",
                    "And everyone is singing",
                    "I hear those sleigh bells ringing",
                    "Santa, won't you bring me the one I really need?",
                    "Won't you please bring my baby to me? Yeah\n",
                    "Oh, I don't want a lot for Christmas",
                    "This is all I'm asking for",
                    "I just wanna see my baby",
                    "Standing right outside my door\n",
                    "Oh, I just want you for my own (for my own, baby)",
                    "More than you could ever know (oh no)",
                    "Make my wish come true (come true)",
                    "Oh, baby, all I want for Christmas is you",
                    "That's all I want for Christmas, baby\n",
                    "All I want for Christmas is you, baby (it's all I want for Christmas)",
                    "All I want for Christmas is you, baby (it's all I want, babe)",
                    "All I want for Christmas is you, baby (yeah, yeah)",
                    "All I want for Christmas is you, baby (woah-ho, woah-ho)",
                    "All I want for Christmas is you, baby (all I want, all I really want is)",
                    "(Want is, want is, want is, want is)",
                    "All I want for Christmas is you, baby",
                    "All I want for Christmas is you, baby",
                    "All I want for Christmas is you, baby",
                    "All I want for Christmas is you, baby",
                    "(All I want, all I really want is)\n",
                  };

                printLyrics(christmasSongLyrics);
                
            }

            else {
                System.out.println("\nInvalid input.");
            }

            System.out.println();
        }
    }

public static void printLyrics(String[] lyrics) throws InterruptedException {
          for (String line : lyrics) {
            for (int i = 0; i < line.length(); i++) {
                System.out.print(line.charAt(i));
                Thread.sleep(150);
            }
            System.out.println();
          }
     }   
}  
