function Books (title, author, page, read) {
    if(!new.target) {
        throw Error("You must use the 'new' operator to call player object");
    }
    this.title = title;
    this.author = author;
    this.page  = page;
    this.read = read;
    this.info = function() {
        console.log(this.title + " by " + this.author + ", " + this.page + ", " + this.read);
    }
};

const title1 = new Books("The Hobbit", "J.R.R. Tolkien", "295 pages",  " not read yet");
title1.info();