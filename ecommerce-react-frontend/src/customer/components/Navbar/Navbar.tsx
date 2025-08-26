import{Avatar, Box, Button, IconButton, useMediaQuery, useTheme } from "@mui/material"
import React from "react"
import AddShoppingCartIcon from "@mui/icons-material/AddShoppingCart";
import StorefrontIcon from "@mui/icons-material/Storefront";
import MenuIcon from '@mui/icons-material/Menu';
import SearchIcon from '@mui/icons-material/Search';
// { mainCategory } from "../../../data/category/mainCategory";
// import CategorySheet from "./CategorySheet";
// import DrawerList from "./DrawerList";
// import { useNavigate, useSearchParams } from "react-router-dom";
 import AccountCircleIcon from "@mui/icons-material/AccountCircle";
// import { useAppDispatch, useAppSelector } from "../../../Redux Toolkit/Store";
// import { fetchUserProfile } from "../../../Redux Toolkit/Customer/UserSlice";
import FavoriteBorderIcon from '@mui/icons-material/FavoriteBorder';
import { FavoriteBorder, Storefront } from "@mui/icons-material";
 
const Navbar=()=>{
    const theme=useTheme();
    const isLarge=useMediaQuery(theme.breakpoints.up("lg"))
    
    return(
       
        <> 
            <Box>
                <div className="flex items-center justify-between px-5 lg:px-20 h-[70px] border-b">     
                    <div className="flex items-center gap-9">  
                      <div className="flex items-center gap-2">
                            <IconButton>
                              <MenuIcon/>
                            </IconButton> 
                            <h1 className="logo cursor-pointer text-lg md:text-2xl text-primary-color">
                                Mobile cafe
                            </h1>    
                        </div>

                        <ul  className="flex items-center font-medium text-grey-800">
                            {["SmartPhones",
                                 "Blutooth",
                                 "Laptop",
                                 "Other Accessories"].map((item)=><li 
                                 className="mainCategory hover:text-primary-color cursor-pointer hover:border-b-2 h-[70px] px-4 border-primary-color 
                                 flex items-center">
                                    {item}
                                 </li>)}
                        </ul>
                      </div> 

                        <div className="flex gap-1 lg:gap-6 items-center">
                          <IconButton>
                             <SearchIcon/>
                          </IconButton>
                        {
                           true ?<Button className="flex items-center gap 2">
                            <Avatar 
                            sx={{width: 29,height: 29}}
                            src="https://thumbnail.imgbin.com/22/20/5/3d-girl-avatar-animated-girl-character-with-glasses-B1jLa3Xa_t.jpg"/> 
                            <h1 className="font-semibold hidden lg:block"> </h1>
                            surbhi
                        </Button>:<Button variant="contained">Login</Button>
                        
                        }

                        <IconButton>
                            <FavoriteBorder sx={{fontSize:29}}/>
                        </IconButton>
                        <IconButton>
                            <AddShoppingCartIcon className="text-gray-700" sx= {{fontSize:29}}/>
                        </IconButton>
                        {isLarge && (
                            <Button startIcon={<StorefrontIcon/>} 
                            variant="outlined">
                            Become Seller
                         </Button>)} 
                    </div>
                        
                </div>
                
            </Box>
        </>
    )
};
export default Navbar;