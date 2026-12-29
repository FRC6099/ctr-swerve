# FRC Programming Setup: Beta WPILib for Windows 11

We are moving from the roboRIO to the Systemcore. Before kickoff, use the beta WPILib installation instructions below to set up the programming environment on your Windows computer.

> **Beta notice:** This is pre-kickoff software. The beta requires a matching Systemcore beta image and FIRST Driver Station beta. Check with a mentor before using it with a robot. After kickoff, use the official kickoff release instead of the beta.

## Before you start

- This team guide is for **64-bit Windows 11**. The WPILib guide lists Windows 11 ARM as unsupported.
- The installer is large; make sure you have a reliable internet connection and enough disk space.
- Smart App Control may need to be disabled if it blocks mounting the official WPILib ISO or running its installer. Ask a mentor to verify the download and approve changing this Windows security setting first.
- If you are setting up after kickoff, return to the WPILib Installation Guide and select the official release for the season.

## Prep Work

1. **Install WPILib before opening the project.** Follow the [WPILib Installation Guide](https://docs.wpilib.org/en/stable/docs/zero-to-motion/wpilib-setup.html) to install the season's WPILib VS Code application, tools, and programming dependencies. Open the project using that WPILib-specific VS Code installation.
2. **Install the beta FIRST Driver Station.** Open the [2027.1.0-beta release](https://github.com/wpilibsuite/FirstDriverStation-Public/releases/tag/v2027.1.0-beta), expand **Assets**, and download `FirstDriverStation-win-x64-2027.1.0-beta.exe` for a standard 64-bit Windows 11 computer (do not choose the ARM64 build). Run the `.exe` installer, then launch FIRST Driver Station. This beta requires the matching 2027.1.0-beta Systemcore image and 2027.1-1.0-beta WPILib. After kickoff, use the official release from the [FIRST Driver Station releases page](https://github.com/wpilibsuite/FirstDriverStation-Public/releases) instead.
3. **Set up FIRST Driver Station.** Open its **Settings** tab, enter your FRC team number, and press Return or click outside the field to apply it. See the [FIRST Driver Station Introduction](https://docs.wpilib.org/en/stable/docs/software/firstdriverstation/first-driver-station-introduction.html) for the interface and other usage details.
4. **Update the Systemcore before deploying code to the robot.** Follow [Imaging your Systemcore](https://docs.wpilib.org/en/stable/docs/zero-to-motion/imaging-your-systemcore.html) to download the correct `.llupdate` file, connect to the Systemcore, and flash the update from its web interface at `robot.local` under **Configure & Update**. Confirm with a mentor that the update matches the Systemcore and WPILib beta you are using. Unlike the roboRIO Imaging Tool, this process updates the Systemcore through its web interface.

## Update ctr-swerve project

Follow these steps:

1. Navigate to the *ctr-swerve* project in Windows Explorer. It should be located in the Documents under a git folder. 
2. Please right click in the open space and select *Show more options* > *Git Bash here*. A git bash terminal should appear. 
3. Perform a `git pull` command in the terminal followed by `git checkout systemcore`. The sample ctr-swerve project has already been upgraded for systemcore, but untested.

If the project cannot be found, please run this command in the git repo folder: `git clone git@github.com:FRC6099/ctr-swerve.git` then follow the instructions above.

## Deploy

Open the 2027 WPILib VS Code application and follow these steps:

1. Select *File > Open Folder...* and open the *ctr-swerve* project folder.
2. Click the *Open WPILib Command Palette* icon on the top right of the VS Code IDE
3. Select *WPILib: Build Project Code*. The project should build successfully
4. Click the command palette again and select *WPILib: Deploy Robot Code*. It should connect and deploy the robot code.
