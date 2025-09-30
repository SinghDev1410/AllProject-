
import { ThemeProvider } from '@emotion/react';
import './App.css';
import Navbar from './Component/Navbar/Navbar';
import { darkTheme } from './Component/Theme/DarkTheme';
import { CssBaseline } from '@mui/material';

function App() {
  return (
    <ThemeProvider ThemeProvider theme={darkTheme}>
      
      <CssBaseline />
      <Navbar />
      
    </ThemeProvider>
  );
}

export default App;
