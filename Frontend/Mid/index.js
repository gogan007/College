// sum.js

const readline = require('readline');

// create interface for input/output
const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout
});

// ask for 3 numbers
rl.question('Enter first number: ', (n1) => {
  rl.question('Enter second number: ', (n2) => {
    rl.question('Enter third number: ', (n3) => {
      const num1 = parseFloat(n1);
      const num2 = parseFloat(n2);
      const num3 = parseFloat(n3);

      const sum = num1 + num2 + num3;
      console.log(`The sum is: ${sum}`);

      rl.close();
    });
  });
});
