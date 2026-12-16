
import { Route, Routes } from 'react-router-dom'
import EmployeeTestPage from './pages/EmployeeTestPage'
import LoginPage from './pages/LoginPage'

function App() {
  
    return (
        <Routes>
            <Route path='/login' element={<LoginPage />} />
            {/*return <EmployeeTestPage />*/}
        </Routes>
    )
}

export default App
