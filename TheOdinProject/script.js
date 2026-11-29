const readline = readline("readline");
let lastName;
let user = {
    name: "Abunuazi",
    age: 20
};
let key = "likes bird";

const rl = readline.createInterface({ input: process.stdin, output: process.stdout });

rl.question("Enter your name: ", (lastName) => {
    console.log("Hello, " + lastName);
    rl.close();
});

user.isAdmin = true;
user[key] = false;


console.log(user.name + " aging " + user.age + "'s of old is admin: " + user.isAdmin +  " and likes birds: " +  user[key]);

delete user[key];
console.log(user[man]);



// displays in browser
/*
alert( user.name);
alert(user.age); 
*/