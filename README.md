# ChequeTools

A Paper plugin for Minecraft 1.20.1 that allows players to create and use cheques for money transactions using the Vault economy API.

## Features

- **Deposit Command**: `/cheque deposit <amount>` - Creates a cheque.
- **Withdraw Command**: `/cheque withdraw` - Deposits money from creator's balance into the player's account.
- **Create Command**: `/cheque create <amount> [creator]` - Allows OP to create cheques for rewards.
- **Cheque Items**: Cheques are paper items with custom NBT data storing amount, creator, and creation time, displayed in the item tooltip.

## Requirements

- Minecraft 1.20.1
- Paper server
- Vault plugin with an economy provider (e.g., Essentials)

## Usage

### For Players

- To create a cheque: `/cheque deposit <amount>`
- To cash in a cheque: Hold the cheque in your main hand and run `/cheque withdraw`

### For Admins/OPs

- To create a reward cheque: `/cheque create <amount> [displayed creator]`

## Permissions

- `chequetools.deposit` (default: true) - Allows using the deposit command.
- `chequetools.withdraw` (default: true) - Allows using the withdraw command.
- `chequetools.create` (default: op) - Allows using the create command.
- 