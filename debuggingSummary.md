# Debugging Summary

One bug I encountered was with adding songs to an album. I was worried it might not work in terms of recursion because the song needed to keep track of its own number to print itself out correctly. To solve this originally, I added a class called album track which contained its own track. I really didn't like that though so I went back and tried a few things and realized I could still have the code be recursive in general but have the album print out the tracks recursively instead of having each track print out itself.

Another bug was spacing. With so many different toString's and so much recursion, I spent a long time fixing everything to make sure there weren't too many or too few spaces. A lot of what helped with this was using super.toString() in `Single` and `this` in `Album`.
