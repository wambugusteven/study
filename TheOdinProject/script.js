/*const readline = require("readline");     

let user = {
    name: "Abunuazi",
    age: 20
};
let key = "likes bird";

const rl = readline.createInterface({ input: process.stdin, output: process.stdout });


rl.question("What do you want to know about the user? (name, age) ", (man) => {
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


const car = {
  make: "Volkswagen",
  model: "Golf",
  year: 2026,
  color: "blue",
  priceUSD: 40000,

 
  applyDiscount: function(discountPercentage) {
    const multiplier = 1 - discountPercentage / 100;
    this.priceUSD *= multiplier;
  },
  
  getSummary() {
    return `${this.year} ${this.make} ${this.model} in ${this.color}, priced at $${this.priceUSD} (USD).`;
  },


};

const rps = {
  playerScore: 0,
  computerScore: 0,
  playRound(playerChoice) {
  },
  getWinningPlayer() {
  },
  reset() {
  
  },
};
*/
// object constructors

function Player (name, maker) {
  if(!new.target) {
    throw Error("You must use the 'new' operator to call player object")
  }
  this.name = name;
  this.maker = maker;
  this.sayName = function () {
    console.log("My name is: " + this.name);
  }
}

const player1 = new Player("Steve", "A");
const player2 = new Player("MacLaghinn", "7");
console.log(player1.name + " " + player1.maker);
player2.sayName();
