const readline = readline("readline");
let user = {
    name: "Abunuazi",
    age: 20
};
let key = "likes bird";

const r1 = readline.createInterface({
    input: Process.stdin,
    output: process.stdout,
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