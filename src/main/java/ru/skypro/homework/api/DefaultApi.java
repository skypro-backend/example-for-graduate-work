//package ru.skypro.homework.api;
//
//import jakarta.validation.Valid;
//
//import java.util.List;
//
//import org.springframework.http.ResponseEntity;
//import org.springframework.lang.Nullable;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RequestPart;
//import org.springframework.web.multipart.MultipartFile;
//import ru.skypro.homework.dto.Ad;
//import ru.skypro.homework.dto.Ads;
//import ru.skypro.homework.dto.Comment;
//import ru.skypro.homework.dto.Comments;
//import ru.skypro.homework.dto.CreateOrUpdateAd;
//import ru.skypro.homework.dto.CreateOrUpdateComment;
//import ru.skypro.homework.dto.ExtendedAd;
//import ru.skypro.homework.dto.Login;
//import ru.skypro.homework.dto.NewPassword;
//import ru.skypro.homework.dto.Register;
//import ru.skypro.homework.dto.UpdateUser;
//import ru.skypro.homework.dto.User;
//
//@RequestMapping({"${openapi.aPIDocumentation.base-path:}"})
//public interface DefaultApi {
//    String PATH_ADD_AD = "/ads";
//    String PATH_ADD_COMMENT = "/ads/{id}/comments";
//    String PATH_DELETE_COMMENT = "/ads/{adId}/comments/{commentId}";
//    String PATH_GET_ADS = "/ads/{id}";
//    String PATH_GET_ADS_ME = "/ads/me";
//    String PATH_GET_ALL_ADS = "/ads";
//    String PATH_GET_COMMENTS = "/ads/{id}/comments";
//    String PATH_GET_USER = "/users/me";
//    String PATH_LOGIN = "/login";
//    String PATH_REGISTER = "/register";
//    String PATH_REMOVE_AD = "/ads/{id}";
//    String PATH_SET_PASSWORD = "/users/set_password";
//    String PATH_UPDATE_ADS = "/ads/{id}";
//    String PATH_UPDATE_COMMENT = "/ads/{adId}/comments/{commentId}";
//    String PATH_UPDATE_IMAGE = "/ads/{id}/image";
//    String PATH_UPDATE_USER = "/users/me";
//    String PATH_UPDATE_USER_IMAGE = "/users/me/image";
//
//    @RequestMapping(
//            method = {RequestMethod.POST},
//            value = {"/ads"},
//            produces = {"application/json"},
//            consumes = {"multipart/form-data"}
//    )
//    ResponseEntity<Ad> addAd(@RequestPart(value = "properties", required = true) @Valid CreateOrUpdateAd properties, @RequestPart(value = "image", required = true) MultipartFile image);
//
//    @RequestMapping(
//            method = {RequestMethod.POST},
//            value = {"/ads/{id}/comments"},
//            produces = {"application/json"},
//            consumes = {"application/json"}
//    )
//    ResponseEntity<Comment> addComment(@PathVariable("id") Integer id, @RequestBody(required = false) @Nullable @Valid CreateOrUpdateComment createOrUpdateComment);
//
//    @RequestMapping(
//            method = {RequestMethod.DELETE},
//            value = {"/ads/{adId}/comments/{commentId}"}
//    )
//    ResponseEntity<Void> deleteComment(@PathVariable("adId") Integer adId, @PathVariable("commentId") Integer commentId);
//
//    @RequestMapping(
//            method = {RequestMethod.GET},
//            value = {"/ads/{id}"},
//            produces = {"application/json"}
//    )
//    ResponseEntity<ExtendedAd> getAds(@PathVariable("id") Integer id);
//
//    @RequestMapping(
//            method = {RequestMethod.GET},
//            value = {"/ads/me"},
//            produces = {"application/json"}
//    )
//    ResponseEntity<Ads> getAdsMe();
//
//    @RequestMapping(
//            method = {RequestMethod.GET},
//            value = {"/ads"},
//            produces = {"application/json"}
//    )
//    ResponseEntity<Ads> getAllAds();
//
//    @RequestMapping(
//            method = {RequestMethod.GET},
//            value = {"/ads/{id}/comments"},
//            produces = {"application/json"}
//    )
//    ResponseEntity<Comments> getComments(@PathVariable("id") Integer id);
//
//    @RequestMapping(
//            method = {RequestMethod.GET},
//            value = {"/users/me"},
//            produces = {"application/json"}
//    )
//    ResponseEntity<User> getUser();
//
//    @RequestMapping(
//            method = {RequestMethod.POST},
//            value = {"/login"},
//            consumes = {"application/json"}
//    )
//    ResponseEntity<Void> login(@RequestBody(required = false) @Nullable @Valid Login login);
//
//    @RequestMapping(
//            method = {RequestMethod.POST},
//            value = {"/register"},
//            consumes = {"application/json"}
//    )
//    ResponseEntity<Void> register(@RequestBody(required = false) @Nullable @Valid Register register);
//
//    @RequestMapping(
//            method = {RequestMethod.DELETE},
//            value = {"/ads/{id}"}
//    )
//    ResponseEntity<Void> removeAd(@PathVariable("id") Integer id);
//
//    @RequestMapping(
//            method = {RequestMethod.POST},
//            value = {"/users/set_password"},
//            consumes = {"application/json"}
//    )
//    ResponseEntity<Void> setPassword(@RequestBody(required = false) @Nullable @Valid NewPassword newPassword);
//
//    @RequestMapping(
//            method = {RequestMethod.PATCH},
//            value = {"/ads/{id}"},
//            produces = {"application/json"},
//            consumes = {"application/json"}
//    )
//    ResponseEntity<Ad> updateAds(@PathVariable("id") Integer id, @RequestBody(required = false) @Nullable @Valid CreateOrUpdateAd createOrUpdateAd);
//
//    @RequestMapping(
//            method = {RequestMethod.PATCH},
//            value = {"/ads/{adId}/comments/{commentId}"},
//            produces = {"application/json"},
//            consumes = {"application/json"}
//    )
//    ResponseEntity<Comment> updateComment(@PathVariable("adId") Integer adId, @PathVariable("commentId") Integer commentId, @RequestBody(required = false) @Nullable @Valid CreateOrUpdateComment createOrUpdateComment);
//
//    @RequestMapping(
//            method = {RequestMethod.PATCH},
//            value = {"/ads/{id}/image"},
//            produces = {"application/octet-stream"},
//            consumes = {"multipart/form-data"}
//    )
//    ResponseEntity<List<byte[]>> updateImage(@PathVariable("id") Integer id, @RequestPart(value = "image", required = true) MultipartFile image);
//
//    @RequestMapping(
//            method = {RequestMethod.PATCH},
//            value = {"/users/me"},
//            produces = {"application/json"},
//            consumes = {"application/json"}
//    )
//    ResponseEntity<UpdateUser> updateUser(@RequestBody(required = false) @Nullable @Valid UpdateUser updateUser);
//
//    @RequestMapping(
//            method = {RequestMethod.PATCH},
//            value = {"/users/me/image"},
//            consumes = {"multipart/form-data"}
//    )
//    ResponseEntity<Void> updateUserImage(@RequestPart(value = "image", required = true) MultipartFile image);
//}
