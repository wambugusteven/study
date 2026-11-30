const readline = require("readline");     

let user = {
    name: "Abunuazi",
    age: 20
};
let key = "likes bird";

const rl = readline.createInterface({ input: process.stdin, output: process.stdout });


rl.question("What do you want to know about the user? (name, age) ", (man) => {   // ADDED: defines `man`
    user.isAdmin = true;
    user[key] = false;

    console.log(user.name + " aging " + user.age + "'s of old is admin: " + user.isAdmin + " and likes birds: " + user[key]);

    delete user[key];
    console.log(user[man]);

    rl.close();
});

function increaseCounterObject(objectCounter) {
  objectCounter.counter += 1;
}

function increaseCounterPrimitive(primitiveCounter) {
  primitiveCounter += 1;
}

const object = { counter: 0 };
let primitive = 0;

increaseCounterObject(object);
increaseCounterPrimitive(primitive);